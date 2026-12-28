"""Texturas, modelos, botín, idioma y etiquetas de los bloques griegos y egipcios."""
import json, os, random
from PIL import Image, ImageDraw

R = os.path.join(os.path.dirname(__file__), "..", "src", "main", "resources")
A, D = R + "/assets/wildwood", R + "/data/wildwood"
NAMES = {"greek_column": ("Columna griega", "Greek Column"), "greek_doric_capital": ("Capitel dórico", "Doric Capital"),
    "greek_ionic_capital": ("Capitel jónico", "Ionic Capital"),
    "greek_corinthian_capital": ("Capitel corintio", "Corinthian Capital"),
    "greek_mosaic": ("Mosaico griego", "Greek Mosaic"), "greek_roof_tiles": ("Tejas griegas", "Greek Roof Tiles"),
    "greek_roof_tile_stairs": ("Escaleras de tejas griegas", "Greek Roof Tile Stairs"), "amphora": ("Ánfora", "Amphora"),
    "egyptian_column": ("Columna papiriforme", "Papyrus Column"),
    "egyptian_lotus_capital": ("Capitel de loto", "Lotus Capital"), "reed_basket": ("Cesta de juncos", "Reed Basket"),
    "palm_mat": ("Estera de palma", "Palm Mat"), "linen_awning": ("Toldo de lino", "Linen Awning")}

def dump(path, obj):
    os.makedirs(os.path.dirname(path), exist_ok=True)
    json.dump(obj, open(path, "w"), indent=1, ensure_ascii=False)

def texture(name, base, paint=None, noise=7):
    r = random.Random(name); img = Image.new("RGBA", (16, 16))
    for x in range(16):
        for y in range(16):
            k = r.randint(-noise, noise)
            img.putpixel((x, y), tuple(max(0, min(255, c + k)) for c in base) + (255,))
    if paint: paint(ImageDraw.Draw(img))
    img.save(f"{A}/textures/block/{name}.png")

def flutes(d):
    for x in (1, 5, 9, 13): d.line([(x, 0), (x, 15)], (182, 176, 160)); d.line([(x + 1, 0), (x + 1, 15)], (250, 247, 236))
def mosaic(d):
    for i in range(0, 16, 4): d.line([(i, 0), (i, 15)], (150, 140, 120)); d.line([(0, i), (15, i)], (150, 140, 120))
    d.polygon([(8, 2), (14, 8), (8, 14), (2, 8)], (38, 72, 110)); d.rectangle([6, 6, 9, 9], (180, 90, 45))
def tiles(d):
    for y in (3, 7, 11, 15): d.line([(0, y), (15, y)], (110, 48, 30))
    for x in (3, 11): d.line([(x, 0), (x, 15)], (205, 112, 70))
def jar(d):
    d.rectangle([0, 4, 15, 6], (60, 30, 20))
    for x in range(1, 16, 4): d.rectangle([x, 9, x + 1, 10], (60, 30, 20))
def reeds(d):
    for y in (4, 9): d.line([(0, y), (15, y)], (90, 100, 50), 2)
    for x in range(2, 16, 4): d.line([(x, 0), (x, 15)], (150, 170, 90))
def weave(d):
    for x in range(0, 16, 4):
        for y in range(0, 16, 4): d.rectangle([x + (y // 4 % 2) * 2, y, x + (y // 4 % 2) * 2 + 1, y + 1], (130, 98, 50))
def linen(d):
    for y in (2, 3, 12, 13): d.line([(0, y), (15, y)], (60, 105, 150) if y in (2, 13) else (180, 120, 50))

texture("greek_column", (230, 225, 210), flutes)
for n in ("greek_doric_capital", "greek_ionic_capital"): texture(n, (232, 227, 212))
texture("greek_corinthian_capital", (228, 222, 204))
texture("greek_mosaic", (222, 212, 186), mosaic)
texture("greek_roof_tiles", (168, 82, 50), tiles)
texture("amphora", (178, 96, 56), jar)
texture("egyptian_column", (206, 172, 104), reeds)
texture("egyptian_lotus_capital", (212, 178, 110))
texture("reed_basket", (184, 146, 80), weave)
texture("palm_mat", (172, 160, 88), weave)
texture("linen_awning", (234, 226, 204), linen, 4)

def box(x1, y1, z1, x2, y2, z2):
    return {"from": [x1, y1, z1], "to": [x2, y2, z2],
            "faces": {f: {"texture": "#all"} for f in ("up", "down", "north", "south", "east", "west")}}
SHAPES = {
    "greek_column": [box(3, 0, 5, 13, 16, 11), box(5, 0, 3, 11, 16, 13), box(4, 0, 4, 12, 16, 12)],
    "greek_doric_capital": [box(3, 0, 3, 13, 7, 13), box(2, 7, 2, 14, 11, 14), box(0, 11, 0, 16, 16, 16)],
    "greek_ionic_capital": [box(3, 0, 3, 13, 9, 13), box(0, 6, 4, 4, 12, 12), box(12, 6, 4, 16, 12, 12), box(0, 12, 0, 16, 16, 16)],
    "greek_corinthian_capital": [box(4, 0, 4, 12, 5, 12), box(3, 5, 3, 13, 9, 13), box(1, 9, 1, 15, 13, 15), box(0, 13, 0, 16, 16, 16),
                                 box(1, 5, 7, 3, 10, 9), box(13, 5, 7, 15, 10, 9), box(7, 5, 1, 9, 10, 3), box(7, 5, 13, 9, 10, 15)],
    "egyptian_column": [box(3, 0, 5, 13, 16, 11), box(5, 0, 3, 11, 16, 13), box(2.5, 12, 2.5, 13.5, 14, 13.5)],
    "egyptian_lotus_capital": [box(4, 0, 4, 12, 4, 12), box(3, 4, 3, 13, 8, 13), box(1, 8, 1, 15, 13, 15), box(0, 13, 0, 16, 16, 16)],
    "amphora": [box(6, 0, 6, 10, 2, 10), box(4, 2, 4, 12, 10, 12), box(6.5, 10, 6.5, 9.5, 13, 9.5), box(5.5, 13, 5.5, 10.5, 15, 10.5),
                box(3, 8, 7, 4, 13, 9), box(12, 8, 7, 13, 13, 9), box(4, 12, 7, 6, 13, 9), box(10, 12, 7, 12, 13, 9)],
    "reed_basket": [box(3, 0, 3, 13, 7, 13), box(2, 7, 2, 14, 9, 14)],
}
T = lambda n: {"all": f"wildwood:block/{n}", "particle": f"wildwood:block/{n}"}
for n in NAMES:
    if n in SHAPES:
        dump(f"{A}/models/block/{n}.json", {"parent": "minecraft:block/block", "textures": T(n), "elements": SHAPES[n]})
    elif n in ("greek_mosaic", "greek_roof_tiles"):
        dump(f"{A}/models/block/{n}.json", {"parent": "minecraft:block/cube_all", "textures": T(n)})
    if n not in ("greek_roof_tile_stairs", "linen_awning"):
        dump(f"{A}/blockstates/{n}.json", {"variants": {"": {"model": f"wildwood:block/{n}"}}})
    dump(f"{A}/models/item/{n}.json", {"parent": f"wildwood:block/{n}"})
    dump(f"{D}/loot_tables/blocks/{n}.json", {"type": "minecraft:block", "pools": [{"rolls": 1,
         "entries": [{"type": "minecraft:item", "name": f"wildwood:{n}"}]}]})
dump(f"{A}/models/block/palm_mat.json", {"parent": "minecraft:block/carpet", "textures": {"wool": "wildwood:block/palm_mat"}})
three = lambda n: {"bottom": f"wildwood:block/{n}", "top": f"wildwood:block/{n}", "side": f"wildwood:block/{n}"}
dump(f"{A}/models/block/linen_awning.json", {"parent": "minecraft:block/slab", "textures": three("linen_awning")})
dump(f"{A}/models/block/linen_awning_top.json", {"parent": "minecraft:block/slab_top", "textures": three("linen_awning")})
dump(f"{A}/models/block/linen_awning_double.json", {"parent": "minecraft:block/cube_all", "textures": T("linen_awning")})
dump(f"{A}/blockstates/linen_awning.json", {"variants": {"type=bottom": {"model": "wildwood:block/linen_awning"},
     "type=top": {"model": "wildwood:block/linen_awning_top"}, "type=double": {"model": "wildwood:block/linen_awning_double"}}})
# escaleras: las 40 combinaciones de vanilla
for suffix, parent in (("", "stairs"), ("_inner", "inner_stairs"), ("_outer", "outer_stairs")):
    dump(f"{A}/models/block/greek_roof_tile_stairs{suffix}.json",
         {"parent": f"minecraft:block/{parent}", "textures": three("greek_roof_tiles")})
variants = {}
for facing, base in (("east", 0), ("south", 90), ("west", 180), ("north", 270)):
    for half in ("bottom", "top"):
        for shape in ("straight", "inner_left", "inner_right", "outer_left", "outer_right"):
            y = base
            if shape != "straight":
                if half == "bottom" and shape.endswith("left"): y -= 90
                if half == "top" and shape.endswith("right"): y += 90
            y %= 360
            suffix = "" if shape == "straight" else "_" + shape.split("_")[0]
            v = {"model": f"wildwood:block/greek_roof_tile_stairs{suffix}"}
            if half == "top": v["x"] = 180
            if y: v["y"] = y
            if y or half == "top": v["uvlock"] = True
            variants[f"facing={facing},half={half},shape={shape}"] = v
dump(f"{A}/blockstates/greek_roof_tile_stairs.json", {"variants": variants})
for lang, i in (("es_cl", 0), ("es_es", 0), ("en_us", 1)):
    p = f"{A}/lang/{lang}.json"; j = json.load(open(p))
    j.update({f"block.wildwood.{n}": t[i] for n, t in NAMES.items()}); dump(p, j)
# herramientas: se suman a las etiquetas que ya existan
for tool, names in (("pickaxe", [n for n in NAMES if n not in ("reed_basket", "palm_mat", "linen_awning")]),
                    ("axe", ["reed_basket"])):
    p = f"{R}/data/minecraft/tags/blocks/mineable/{tool}.json"
    old = json.load(open(p))["values"] if os.path.exists(p) else []
    dump(p, {"replace": False, "values": old + [f"wildwood:{n}" for n in names if f"wildwood:{n}" not in old]})
print("bloques ok")
