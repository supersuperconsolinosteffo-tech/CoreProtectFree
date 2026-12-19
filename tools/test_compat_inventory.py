"""Unit tests for the dated publisher-metadata inventory (no network access)."""
import unittest

from tools.compat_inventory import matching_plugin, version_key


def release(version, kind, published, *, game='1.21', loader='paper'):
    return {
        'id': f'id-{version}',
        'version_number': version,
        'version_type': kind,
        'date_published': published,
        'game_versions': [game],
        'loaders': [loader],
        'files': [{
            'primary': True,
            'filename': f'{version}.jar',
            'url': f'https://example.invalid/{version}.jar',
            'hashes': {'sha512': 'abc'},
        }],
    }


class VersionKeyTests(unittest.TestCase):
    def test_numeric_release_ordering(self):
        versions = ['1.20.4', '1.20.10', '1.21', '26.2', '26.3']
        self.assertEqual(sorted(versions, key=version_key), versions)

    def test_rejects_non_numeric_or_empty_ids(self):
        for value in ('', '1.21-pre1', '1..2', None, 1.21):
            with self.subTest(value=value), self.assertRaises(ValueError):
                version_key(value)


class MatchingPluginTests(unittest.TestCase):
    def test_newest_stable_wins_over_newer_prerelease_and_listing_order(self):
        rows = [
            release('beta-new', 'beta', '2026-03-01T00:00:00Z'),
            release('stable-old', 'release', '2026-01-01T00:00:00Z'),
            release('stable-new', 'release', '2026-02-01T00:00:00Z'),
        ]
        selected = matching_plugin(rows, '1.21')
        self.assertEqual(selected['version'], 'stable-new')
        self.assertEqual(selected['version_type'], 'release')
        self.assertEqual(selected['status'], 'publisher-listed; runtime pending')

    def test_newest_prerelease_is_used_only_without_a_stable_match(self):
        rows = [
            release('alpha-old', 'alpha', '2026-01-01T00:00:00Z'),
            release('beta-new', 'beta', '2026-02-01T00:00:00Z'),
        ]
        selected = matching_plugin(rows, '1.21')
        self.assertEqual(selected['version'], 'beta-new')
        self.assertEqual(selected['version_type'], 'beta')

    def test_nonmatching_game_version_is_not_selected(self):
        result = matching_plugin([release('other', 'release', '2026-01-01T00:00:00Z', game='1.20.4')], '1.21')
        self.assertEqual(result['status'], 'no publisher-listed compatible release found')

    def test_publisher_error_and_malformed_metadata_fail_closed(self):
        cases = [
            ({'_error': 'HTTP 502'}, 'unresolved'),
            ({'unexpected': []}, 'unresolved'),
            ([None], 'unresolved'),
            ([{'game_versions': [], 'loaders': [], 'version_type': []}], 'unresolved'),
            ([release('bad-date', 'release', 'not-a-date')], 'unresolved'),
        ]
        for payload, status in cases:
            with self.subTest(payload=payload):
                self.assertEqual(matching_plugin(payload, '1.21')['status'], status)

    def test_no_publisher_metadata_claims_chronicle_runtime_support(self):
        selected = matching_plugin([release('listed', 'release', '2026-01-01T00:00:00Z')], '1.21')
        self.assertEqual(selected['status'], 'publisher-listed; runtime pending')
        self.assertNotIn('runtime tested', selected['status'].lower())


if __name__ == '__main__':
    unittest.main()
