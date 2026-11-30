#!/usr/bin/env python3
"""Independent decoder for Chronicle event payloads, for test assertions.

Deliberately written from the format description rather than by porting the Java code,
so a bug shared between encoder and decoder is less likely to cancel out. Supports v1
(Chronicle <= 1.0.1) and v2 (1.1.0+).

The key dictionary below is a persisted contract; it must match PayloadCodec.KNOWN_KEYS.
"""
import uuid as _uuid

KNOWN_KEYS = [
    None, "bdBefore", "bdAfter", "tileBefore", "tileAfter", "source", "session",
    "srcTable", "srcRow", "cpMeta", "cpItem", "cpBlockData", "item", "itemBefore",
    "itemAfter", "text", "lines", "entity", "entityType", "reason", "command",
    "holder", "slot", "amount", "world", "note", "target", "cause", "op", "count",
    "name", "uuid",
]

NS = "minecraft:"


class _Reader:
    def __init__(self, b):
        self.b = b
        self.p = 0

    def u8(self):
        if self.p >= len(self.b):
            raise ValueError("truncated payload")
        v = self.b[self.p]
        self.p += 1
        return v

    def u64(self):
        if self.p + 8 > len(self.b):
            raise ValueError("truncated uuid")
        v = int.from_bytes(self.b[self.p:self.p + 8], "big")
        self.p += 8
        return v

    def raw(self, n):
        if n < 0 or self.p + n > len(self.b):
            raise ValueError("truncated bytes")
        out = self.b[self.p:self.p + n]
        self.p += n
        return out

    def varint(self):
        v = 0
        shift = 0
        while True:
            c = self.u8()
            v |= (c & 0x7F) << shift
            if not (c & 0x80):
                return v
            shift += 7
            if shift > 63:
                raise ValueError("varint overflow")

    def varlong(self):
        v = self.varint()
        return (v >> 1) ^ -(v & 1)

    def string(self):
        return self.raw(self.varint()).decode("utf-8")


def decode(raw):
    """Return an ordered dict of payload entries. Raises ValueError on malformed data."""
    if raw is None or len(raw) == 0:
        return {}
    raw = bytes(raw)
    version = raw[0]
    if version == 1:
        return _decode_v1(raw)
    if version != 2:
        raise ValueError(f"unsupported payload version {version}")
    r = _Reader(raw)
    r.u8()
    count = r.varint()
    if count < 0 or count > len(raw):
        raise ValueError(f"invalid entry count {count}")
    out = {}
    for _ in range(count):
        ki = r.varint()
        if ki == 0:
            key = r.string()
        elif 0 < ki < len(KNOWN_KEYS):
            key = KNOWN_KEYS[ki]
        else:
            raise ValueError(f"unknown key index {ki}")
        tag = r.u8()
        if tag == 0:
            out[key] = None
        elif tag == 1:
            out[key] = r.string()
        elif tag == 5:
            out[key] = NS + r.string()
        elif tag == 6:
            hi, lo = r.u64(), r.u64()
            out[key] = str(_uuid.UUID(int=(hi << 64) | lo))
        elif tag == 2:
            out[key] = r.varlong()
        elif tag == 3:
            out[key] = r.raw(r.varint())
        elif tag == 4:
            out[key] = r.u8() != 0
        else:
            raise ValueError(f"unknown tag {tag}")
    return out


def _decode_v1(raw):
    import io
    import struct
    f = io.BytesIO(raw)
    if f.read(1)[0] != 1:
        raise ValueError("bad v1 version")
    (count,) = struct.unpack(">H", f.read(2))
    out = {}
    for _ in range(count):
        (n,) = struct.unpack(">H", f.read(2))
        key = f.read(n).decode("utf-8")
        tag = f.read(1)[0]
        if tag == 0:
            out[key] = None
        elif tag == 1:
            (n,) = struct.unpack(">H", f.read(2))
            out[key] = f.read(n).decode("utf-8")
        elif tag == 2:
            (out[key],) = struct.unpack(">q", f.read(8))
        elif tag == 3:
            (n,) = struct.unpack(">i", f.read(4))
            out[key] = f.read(n)
        elif tag == 4:
            out[key] = f.read(1)[0] != 0
        else:
            raise ValueError(f"unknown v1 tag {tag}")
    return out


def version(raw):
    return None if not raw else bytes(raw)[0]
