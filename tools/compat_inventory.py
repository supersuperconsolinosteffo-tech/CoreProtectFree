#!/usr/bin/env python3
"""Resolve published Minecraft/Paper/WorldEdit/FAWE metadata; this is not runtime evidence."""
import datetime as dt
import json
import re
import sys
import time
import urllib.error
import urllib.request
from pathlib import Path

CUTOFF = dt.datetime.fromisoformat('2026-11-29T23:59:59+00:00')
START = (1, 20, 4)
UA = 'ChronicleCompatibilityInventory/1.0 (read-only CI)'


def get_json(url):
    req = urllib.request.Request(url, headers={'User-Agent': UA, 'Accept': 'application/json'})
    with urllib.request.urlopen(req, timeout=35) as r:
        return json.load(r)


def version_key(value):
    return tuple(int(x) for x in re.findall(r'\d+', value))


def version_date(value):
    return dt.datetime.fromisoformat(value.replace('Z', '+00:00'))


def latest_modrinth(project):
    try:
        values = get_json(f'https://api.modrinth.com/v2/project/{project}/version')
        return values
    except Exception as exc:
        return {'_error': f'{type(exc).__name__}: {exc}'}


def matching_plugin(releases, mc):
    if isinstance(releases, dict) and '_error' in releases:
        return {'status': 'unresolved', 'reason': releases['_error']}
    for release in releases:
        game_versions = release.get('game_versions', [])
        loaders = {x.lower() for x in release.get('loaders', [])}
        if mc not in game_versions or not loaders.intersection({'paper', 'bukkit', 'spigot'}):
            continue
        files = release.get('files', [])
        primary = next((f for f in files if f.get('primary')), files[0] if files else {})
        return {
            'status': 'publisher-listed; runtime pending',
            'version': release.get('version_number'),
            'version_id': release.get('id'),
            'game_versions': game_versions,
            'loaders': sorted(loaders),
            'file': primary.get('filename'),
            'sha512': primary.get('hashes', {}).get('sha512'),
            'url': primary.get('url'),
        }
    return {'status': 'no publisher-listed compatible release found'}


def paper_build(mc):
    url = f'https://fill.papermc.io/v3/projects/paper/versions/{mc}/builds?channel=STABLE'
    try:
        rows = get_json(url)
        if isinstance(rows, dict):
            rows = rows.get('builds', rows.get('data', []))
        if not rows:
            raise ValueError('v3 returned no stable builds')
        rows = sorted(rows, key=lambda x: int(x.get('id', x.get('build', 0))), reverse=True)
        row = rows[0]
        download = row.get('downloads', {}).get('server:default', {})
        return {
            'status': 'stable build resolved',
            'build': row.get('id', row.get('build')),
            'channel': row.get('channel', 'STABLE'),
            'sha256': download.get('checksums', {}).get('sha256'),
            'download_url': download.get('url'),
            'api_url': url,
        }
    except Exception as v3_exc:
        v3_error = f'{type(v3_exc).__name__}: {v3_exc}'
    # The legacy v2 endpoint remains useful for versions which v3 omits from its
    # stable listing. Do not silently substitute a neighboring Minecraft version.
    v2_url = f'https://api.papermc.io/v2/projects/paper/versions/{mc}/builds'
    try:
        data = get_json(v2_url)
        stable = [x for x in data.get('builds', []) if x.get('channel') == 'default']
        if stable:
            build = max(int(x['build']) for x in stable)
            return {
                'status': 'stable build resolved via v2 fallback',
                'build': build,
                'channel': 'default',
                'sha256': None,
                'download_url': f'https://api.papermc.io/v2/projects/paper/versions/{mc}/builds/{build}/downloads/paper-{mc}-{build}.jar',
                'api_url': v2_url,
                'v3_note': v3_error,
            }
        return {'status': 'no default-channel build returned', 'api_url': v2_url,
                'v3_note': v3_error}
    except Exception as v2_exc:
        return {'status': 'unresolved', 'api_url': url,
                'reason': f'v3={v3_error}; v2={type(v2_exc).__name__}: {v2_exc}'}


def main():
    manifest = get_json('https://piston-meta.mojang.com/mc/game/version_manifest_v2.json')
    stable = []
    for entry in manifest.get('versions', []):
        if entry.get('type') != 'release':
            continue
        key = version_key(entry['id'])
        if key < START or version_date(entry['releaseTime']) > CUTOFF:
            continue
        stable.append(entry)
    stable.sort(key=lambda x: version_key(x['id']))
    if not stable:
        raise RuntimeError('No stable Minecraft releases resolved after 1.20.4')

    java_by_version = {}
    for entry in stable:
        try:
            metadata = get_json(entry['url'])
            jv = metadata.get('javaVersion', {}).get('majorVersion')
            java_by_version[entry['id']] = {'major': jv, 'source': entry['url']}
        except Exception as exc:
            java_by_version[entry['id']] = {'major': None, 'error': f'{type(exc).__name__}: {exc}'}

    worldedit = latest_modrinth('worldedit')
    fawe = latest_modrinth('fastasyncworldedit')
    results = []
    for entry in stable:
        mc = entry['id']
        print(f'Resolving {mc} …', flush=True)
        results.append({
            'minecraft': mc,
            'minecraft_release_time': entry['releaseTime'],
            'minecraft_manifest_url': entry['url'],
            'java': java_by_version[mc],
            'paper': paper_build(mc),
            'worldedit_separate_install': matching_plugin(worldedit, mc),
            'fawe_install_instead_of_worldedit': matching_plugin(fawe, mc),
            'runtime_status': 'pending; discovery metadata is not compatibility-test evidence',
        })
        time.sleep(0.15)

    report = {
        'repository': 'supersuperconsolinosteffo-tech/CoreProtectFree',
        'cutoff_utc': CUTOFF.isoformat(),
        'inventory_source_commit': __import__('os').environ.get('GITHUB_SHA', 'local-uncommitted'),
        'compatibility_baseline': 'c4bf37a6dcc8223e0f70a5304dfc920aefa91473',
        'range_start': '1.20.4',
        'latest_stable_as_of_cutoff': stable[-1]['id'],
        'discovery_sources': {
            'minecraft_releases': 'https://piston-meta.mojang.com/mc/game/version_manifest_v2.json',
            'paper_builds': 'https://fill.papermc.io/v3/projects/paper/versions/{version}/builds?channel=STABLE',
            'worldedit_metadata': 'https://api.modrinth.com/v2/project/worldedit/version',
            'fawe_metadata': 'https://api.modrinth.com/v2/project/fastasyncworldedit/version',
        },
        'integration_test_relationship': 'WorldEdit and FAWE are separate server installs; FAWE supplies a WorldEdit fork and is tested instead of standalone WorldEdit, not alongside it.',
        'versions': results,
        'notice': 'Publisher metadata indicates versions advertised for a Minecraft version; it does not establish Chronicle runtime compatibility. Only successful real-server matrix runs may promote a combination to tested.',
    }
    out = Path('compatibility-inventory')
    out.mkdir(exist_ok=True)
    (out / 'compatibility-inventory.json').write_text(json.dumps(report, indent=2) + '\n')
    header = '| Minecraft | Release date | Java major | Paper stable build | WorldEdit listed version | FAWE listed version | Chronicle status |'
    lines = [
        '# Compatibility inventory (published metadata; not runtime evidence)', '',
        f"Cutoff: `{report['cutoff_utc']}`. Latest stable identified: **{report['latest_stable_as_of_cutoff']}**.", '',
        'WorldEdit and FAWE columns are publisher metadata candidates. WorldEdit is installed alone; FAWE replaces it and is installed instead, never co-installed. Every Chronicle status remains pending until real-server tests pass.', '',
        header, '|---|---|---:|---:|---|---|---|',
    ]
    for row in results:
        java = row['java'].get('major') or 'unresolved'
        paper = row['paper'].get('build', row['paper'].get('status', 'unresolved'))
        we = row['worldedit_separate_install'].get('version', row['worldedit_separate_install'].get('status'))
        fawe_v = row['fawe_install_instead_of_worldedit'].get('version', row['fawe_install_instead_of_worldedit'].get('status'))
        date = row['minecraft_release_time'][:10]
        lines.append(f"| {row['minecraft']} | {date} | {java} | {paper} | {we} | {fawe_v} | **Pending** |")
    (out / 'compatibility-inventory.md').write_text('\n'.join(lines) + '\n')
    print(f"Resolved {len(results)} stable releases; latest={stable[-1]['id']}")
    print(f"Reports: {out}/compatibility-inventory.json and .md")


if __name__ == '__main__':
    try:
        main()
    except Exception as exc:
        print(f'Inventory failed: {type(exc).__name__}: {exc}', file=sys.stderr)
        raise
