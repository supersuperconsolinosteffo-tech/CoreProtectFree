#!/usr/bin/env python3
"""Minimal Source RCON client used to drive the local Paper test server."""
import socket, struct, sys, time

def pack(rid, typ, body):
    payload = struct.pack('<ii', rid, typ) + body.encode('utf-8') + b'\x00\x00'
    return struct.pack('<i', len(payload)) + payload

def read_exact(sock, n):
    buf = b''
    while len(buf) < n:
        chunk = sock.recv(n - len(buf))
        if not chunk:
            raise ConnectionError('rcon closed')
        buf += chunk
    return buf

def read_packet(sock):
    (length,) = struct.unpack('<i', read_exact(sock, 4))
    data = read_exact(sock, length)
    rid, typ = struct.unpack('<ii', data[:8])
    return rid, typ, data[8:-2].decode('utf-8', 'replace')

class Rcon:
    def __init__(self, host='127.0.0.1', port=25575, password='chronicletest', timeout=30):
        self.sock = socket.create_connection((host, port), timeout=timeout)
        self.sock.settimeout(timeout)
        self.sock.sendall(pack(1, 3, password))
        rid, typ, body = read_packet(self.sock)
        if rid == -1:
            raise PermissionError('rcon auth failed')
        self.rid = 100

    def command(self, cmd):
        self.rid += 1
        self.sock.sendall(pack(self.rid, 2, cmd))
        rid, typ, body = read_packet(self.sock)
        return body

    def close(self):
        self.sock.close()

if __name__ == '__main__':
    r = Rcon()
    for cmd in sys.argv[1:]:
        print(r.command(cmd))
    r.close()
