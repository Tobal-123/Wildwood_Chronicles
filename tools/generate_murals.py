"""Texturas y datos de las pinturas murales (se registran en MythCultures). Uso: python3 tools/generate_murals.py"""
import json, os, random
from PIL import Image, ImageDraw
from antiquity import *

A = RES + "/assets/wildwood"
PLASTER, OCHRE, BLUE, GREEN, DARK, SKIN, WHITE = ((222, 196, 142), (168, 72, 36), (40, 92, 150), (62, 118, 80),
                                                  (40, 28, 20), (170, 100, 60), (240, 236, 220))

def figure(d):
    d.rectangle([0, 0, 15, 1], BLUE); d.rectangle([0, 14, 15, 15], OCHRE)
    d.rectangle([6, 3, 9, 5], SKIN); d.rectangle([5, 3, 6, 6], DARK); d.rectangle([6, 6, 9, 9], SKIN)
    d.rectangle([5, 6, 10, 6], BLUE); d.rectangle([6, 9, 9, 11], WHITE)
    d.line([(9, 7), (13, 5)], SKIN); d.line([(6, 12), (5, 13)], SKIN); d.line([(9, 12), (11, 13)], SKIN)

def offering(d):
    d.rectangle([0, 0, 15, 1], GREEN); d.rectangle([2, 10, 13, 11], OCHRE); d.line([(7, 12), (7, 15)], OCHRE, 2)
    for x, c in ((3, GREEN), (6, OCHRE), (9, BLUE), (12, DARK)):
        d.ellipse([x - 1, 6, x + 1, 9], c)
    d.line([(8, 3), (8, 6)], GREEN); d.polygon([(6, 2), (10, 2), (8, 4)], BLUE)

def fresco(d):
    d.rectangle([0, 0, 15, 2], (150, 52, 40)); d.rectangle([0, 13, 15, 15], (40, 32, 28))
    for x in (2, 10):
        d.ellipse([x, 4, x + 2, 6], DARK); d.polygon([(x + 1, 6), (x - 1, 12), (x + 3, 12)], (150, 52, 40))
    d.line([(5, 8), (9, 8)], DARK)

BLOCKS = {"egyptian_mural": (PLASTER, figure, "Pintura mural egipcia", "Egyptian Mural"),
          "egyptian_mural_offering": (PLASTER, offering, "Mural de ofrendas", "Offering Mural"),
          "greek_fresco": ((232, 224, 204), fresco, "Fresco griego", "Greek Fresco")}
for name, (base, draw, es, en) in BLOCKS.items():
    r = random.Random(name); img = Image.new("RGBA", (16, 16))
    for x in range(16):
        for y in range(16):
            k = r.randint(-6, 6); img.putpixel((x, y), tuple(min(255, max(0, c + k)) for c in base) + (255,))
    draw(ImageDraw.Draw(img)); img.save(f"{A}/textures/block/{name}.png")
    dump(f"{A}/models/block/{name}.json", {"parent": "minecraft:block/cube_all", "textures": {"all": f"wildwood:block/{name}"}})
    dump(f"{A}/blockstates/{name}.json", {"variants": {"": {"model": f"wildwood:block/{name}"}}})
    dump(f"{A}/models/item/{name}.json", {"parent": f"wildwood:block/{name}"})
    dump(f"{OWN}/loot_tables/blocks/{name}.json", {"type": "minecraft:block", "pools": [
        {"rolls": 1, "entries": [{"type": "minecraft:item", "name": f"wildwood:{name}"}]}]})
lang({f"block.wildwood.{n}": (v[2], v[3]) for n, v in BLOCKS.items()})
p = RES + "/data/minecraft/tags/blocks/mineable/pickaxe.json"
old = json.load(open(p))["values"]
dump(p, {"replace": False, "values": old + [f"wildwood:{n}" for n in BLOCKS if f"wildwood:{n}" not in old]})
print("murales ok")
