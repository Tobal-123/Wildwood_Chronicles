"""Ropa de los aldeanos culturales (región x variante, y accesorios por oficio) y frisos tallados."""
import json, os, random
from PIL import Image, ImageDraw

A = os.path.join(os.path.dirname(__file__), "..", "src", "main", "resources", "assets", "wildwood")
D = os.path.join(A, "..", "..", "data", "wildwood")

def rgb(h): return tuple(int(h[i:i + 2], 16) for i in (0, 2, 4)) + (255,)
def shade(c, k): return tuple(max(0, min(255, v + k)) for v in c[:3]) + (255,)

class Skin:
    def __init__(self, seed):
        self.img = Image.new("RGBA", (128, 64)); self.d = ImageDraw.Draw(self.img); self.r = random.Random(seed)
    def rect(self, x, y, w, h, c, noise=6):
        for i in range(x, x + w):
            for j in range(y, y + h):
                self.img.putpixel((i, j), shade(c, self.r.randint(-noise, noise)))
    def box(self, u, v, w, h, d, c, noise=6):
        self.rect(u + d, v, w, d, shade(c, 10), noise); self.rect(u + d + w, v, w, d, shade(c, -18), noise)
        self.rect(u, v + d, 2 * (w + d), h, c, noise)
    def band(self, u, v, w, d, row, c, height=1):     # franja alrededor de una pieza
        self.rect(u, v + d + row, 2 * (w + d), height, c, 4)

def head(k, skin, hair, style):
    k.box(0, 0, 8, 8, 8, skin, 4)
    if style != "shaved":
        k.rect(8, 0, 8, 8, hair); k.rect(0, 8, 32, 2, hair)
        k.rect(24, 8, 8, 7 if style == "long" else 4, hair)
        k.rect(0, 10, 3 if style == "long" else 2, 4 if style == "long" else 2, hair)
        k.rect(21 if style == "long" else 22, 10, 3 if style == "long" else 2, 4 if style == "long" else 2, hair)
    for x in (9, 13):                                  # dos ojos, solo al frente
        k.d.point((x, 12), (245, 242, 235, 255)); k.d.point((x + 1, 12), (45, 28, 18, 255))
        k.d.line([(x, 11), (x + 1, 11)], shade(hair, -10))
    k.rect(11, 13, 2, 1, shade(skin, -18), 0); k.rect(10, 14, 4, 1, shade(skin, -45), 0)
    if style == "beard":
        k.rect(8, 14, 8, 2, hair); k.rect(10, 14, 4, 1, shade(skin, -45), 0)

def legs_arms(k, skin, sleeve, sleeve_len, leg, leg_len, shoe, shoe_len):
    k.box(40, 16, 4, 12, 4, skin, 4); k.box(0, 16, 4, 12, 4, skin, 4)
    k.band(40, 16, 4, 4, 0, sleeve, sleeve_len); k.rect(44, 16, 4, 4, sleeve)
    if leg_len:
        k.band(0, 16, 4, 4, 0, leg, leg_len); k.rect(4, 16, 4, 4, leg)
    k.band(0, 16, 4, 4, 12 - shoe_len, shoe, shoe_len)

def brim(k, c):
    k.box(64, 0, 12, 1, 12, c, 8)

def weave(k, u, v, w, d, row, c1, c2):                # franja tejida escalonada
    for x in range(u, u + 2 * (w + d)):
        k.img.putpixel((x, v + d + row), c1 if x % 4 < 2 else c2)
        k.img.putpixel((x, v + d + row + 1), c2 if x % 4 < 2 else c1)

SKINS = {"criollo": ("c98e68", "d9a57e", "b07a56"), "greek": ("c99068", "d8a67c", "b98058"),
         "egyptian": ("a5694a", "b57a52", "8c5638")}
HAIR = ("2b1c12", "4a2e18", "15100d")
CRIOLLO = {  # camisa, prenda, pantalón, faja, extras
    "north": (("eee6d2", "e6d6b4", "f4efe2"), ("c8a066", "b5653f", "d2b48c"), "a98a66", "a8552f", "hat"),
    "central": (("e8e0cc", "f0ead8", "ddd0b0"), ("6e4a2e", "8c3b32", "6b7040"), "31384f", "a8742c", "hat"),
    "frontier": (("cfc6b4", "b9b0a0", "d6ccb8"), ("6e1f22", "24305c", "55555a"), "2e2420", "9c2a26", "poncho"),
    "south": (("8c8a84", "a39a86", "77808a"), ("2f4a30", "3f2c20", "45506a"), "2b2b2b", "5a4030", "cape"),
    "chiloe": (("e4ddcc", "cfc9bc", "b8b4aa"), ("232f52", "4a4d52", "243d2c"), "3b2c22", "7a7468", "poncho"),
}

def criollo(region, variant):
    shirts, clothes, trousers, sash, extra = CRIOLLO[region]
    k = Skin(f"{region}{variant}"); skin = rgb(SKINS["criollo"][variant]); hair = rgb(HAIR[(variant + len(region)) % 3])
    shirt, cloth, leg = rgb(shirts[variant]), rgb(clothes[variant]), rgb(trousers)
    head(k, skin, hair, ("short", "beard", "long")[variant])
    legs_arms(k, skin, shirt, 10, leg, 9 if region != "north" else 8, rgb("3a2618"),
              5 if region in ("south", "chiloe") else 3)
    k.box(16, 16, 8, 12, 4, shirt)
    for x0 in (20, 25):                                # jubón o chaleco abierto
        k.rect(x0, 20, 3, 9, cloth)
    k.rect(32, 20, 8, 9, cloth); k.rect(16, 20, 4, 9, cloth); k.rect(28, 20, 4, 9, cloth)
    k.band(16, 16, 8, 4, 9, rgb(sash), 2)
    if extra == "hat" or (region == "chiloe" and variant == 1):
        straw = rgb("c9a35f") if region == "north" else rgb("5a4028") if variant else rgb("2c2420")
        brim(k, straw); k.box(64, 50, 6, 4, 6, straw); k.band(64, 50, 6, 6, 3, rgb(sash))
    elif region == "south":                            # capucha
        k.box(32, 0, 8, 8, 8, shade(cloth, -10)); k.rect(40, 9, 8, 7, (0, 0, 0, 0), 0)
        k.img.paste((0, 0, 0, 0), (40, 9, 48, 16))
    if extra in ("poncho",) or (region == "central" and variant == 2):
        base = rgb(clothes[(variant + 1) % 3])
        k.box(64, 16, 10, 9, 6, base, 8)
        weave(k, 64, 16, 10, 6, 2, rgb("d8cdb4"), rgb(sash)); weave(k, 64, 16, 10, 6, 6, rgb(sash), rgb("1d1a18"))
    if extra == "cape" or (region == "frontier" and variant == 2):
        k.box(96, 16, 10, 16, 1, shade(cloth, -14), 8)
    return k.img

def greek(region, variant):
    palette = {"attica": ("efe9da", "d9c49a", "7b9ac0"), "laconia": ("9c4636", "b07a3c", "b9aa8c"),
               "ionia": ("5d8fb0", "c7665a", "e3c96a"), "macedonia": ("6e4f34", "4c5038", "75463a")}[region]
    k = Skin(f"{region}{variant}"); skin = rgb(SKINS["greek"][variant]); hair = rgb(HAIR[variant])
    tunic = rgb(palette[variant]); trim = rgb("2f4f8f" if region != "laconia" else "4a1f18")
    head(k, skin, hair, ("short", "beard", "long")[variant])
    legs_arms(k, skin, tunic, 3, tunic, 0, rgb("7a5230"), 1)
    for row in (7, 9):                                 # tiras de sandalia
        k.band(0, 16, 4, 4, row, rgb("7a5230"))
    k.box(16, 16, 8, 12, 4, tunic); k.band(16, 16, 8, 4, 8, rgb("7a5230"))
    k.band(16, 16, 8, 4, 0, trim)
    k.box(64, 34, 9, 9, 5, tunic)                      # faldón del quitón
    if region != "laconia":
        k.band(64, 34, 9, 5, 7, trim, 1)
        for x in range(64, 92, 3):
            k.d.point((x, 34 + 5 + 6), trim)
    if region == "macedonia" or variant == 2:          # manto
        k.box(96, 16, 10, 16, 1, rgb(palette[(variant + 1) % 3]), 7)
    return k.img

def egyptian(region, variant):
    linen = rgb({"lower": "f2f0e8", "upper": "e9ddc0", "desert": "d8c196", "urban": "f7f5ee"}[region])
    accent = rgb({"lower": "2f6fa8", "upper": "b9752f", "desert": "8a6238", "urban": "d2a62c"}[region])
    k = Skin(f"{region}{variant}"); skin = rgb(SKINS["egyptian"][variant])
    head(k, skin, rgb("15100d"), ("short", "long", "shaved")[variant])
    long_robe = region in ("desert", "urban")
    legs_arms(k, skin, linen if long_robe else skin, 8 if region == "desert" else 1, linen, 0, rgb("9a7444"), 1)
    k.box(16, 16, 8, 12, 4, linen if (long_robe or variant == 1) else skin, 4)
    k.band(16, 16, 8, 4, 9, accent, 2)
    k.box(64, 34, 9, 9, 5, linen, 4); k.rect(64 + 5 + 3, 34 + 5, 3, 8, accent)
    if region == "desert":                             # pañuelo contra la arena
        k.box(32, 0, 8, 8, 8, linen); k.img.paste((0, 0, 0, 0), (40, 10, 48, 16))
        k.box(96, 16, 10, 16, 1, shade(linen, -14))
    if region == "urban":
        k.rect(20, 20, 8, 2, accent); k.rect(21, 22, 6, 1, rgb("2f6fa8"))
    return k.img

PROFESSIONS = ("armorer", "butcher", "cartographer", "cleric", "farmer", "fisherman", "fletcher", "leatherworker",
               "librarian", "mason", "nitwit", "shepherd", "toolsmith", "weaponsmith")

def job(culture, name):
    k = Skin(culture + name)
    leather, dark, linen = rgb("7a4f2c"), rgb("3d2a1a"), rgb("e8e0c8")
    def apron(c):
        k.rect(21, 23, 6, 9, c)
        if culture != "criollo":
            k.rect(64 + 5 + 1, 34 + 5, 7, 7, c)
        k.rect(20, 25, 8, 1, shade(c, -30), 2)
    def belt(c): k.band(16, 16, 8, 4, 10, c)
    def bag(c):
        for i in range(9):
            k.rect(20 + i * 7 // 8, 20 + i, 1, 1, shade(c, -20), 2)
        k.rect(25, 28, 3, 4, c)
    def collar(c1, c2): k.rect(20, 20, 8, 2, c1); k.rect(21, 22, 6, 1, c2)
    def cuffs(c): k.band(40, 16, 4, 4, 8, c, 3)
    def mantle(c):                                     # manto sobre un hombro
        for i in range(10):
            k.rect(max(20, 27 - i), 20 + i, 3, 1, c, 4)
        k.rect(32, 20, 8, 10, c)
    if name in ("armorer", "toolsmith", "weaponsmith"):
        apron(leather if culture != "egyptian" or name != "toolsmith" else rgb("b8a888")); cuffs(dark)
        if name == "armorer": collar(rgb("a8742c"), rgb("6e4a1e"))
        if name == "weaponsmith": belt(rgb("8a1f1f"))
    elif name == "butcher": apron(rgb("d9d2c4")); k.rect(23, 27, 2, 3, rgb("8a2a22"))
    elif name == "leatherworker": apron(rgb("9a6a3a")); belt(dark); cuffs(leather)
    elif name == "mason": apron(rgb("8a8a86")); belt(dark)
    elif name == "farmer":
        belt(rgb("7a8a3a")); bag(rgb("b09a5a"))
        if culture != "criollo":                       # sombrero o pañuelo de trabajo
            c = rgb("c9a35f") if culture == "greek" else linen
            k.box(64, 0, 12, 1, 12, c)
    elif name == "fisherman": belt(rgb("cbb98a")); bag(rgb("5a7a8a")); k.band(16, 16, 8, 4, 2, rgb("cbb98a"))
    elif name == "fletcher": bag(leather); cuffs(leather); k.rect(33, 20, 4, 6, dark); k.rect(34, 19, 2, 2, linen)
    elif name == "shepherd": mantle(rgb("d8d0bc")); belt(dark)
    elif name == "cartographer": bag(leather); mantle(rgb("6a6a58")); k.rect(22, 29, 4, 2, linen)
    elif name == "librarian":
        mantle(rgb("31384f" if culture == "criollo" else "d8d0bc"))
        k.rect(21, 27, 2, 4, dark); k.d.point((21, 27), (220, 190, 90, 255)); k.rect(24, 28, 3, 2, linen)
    elif name == "cleric":
        if culture == "egyptian": collar(rgb("d2a62c"), rgb("2f6fa8")); k.rect(21, 23, 6, 9, rgb("f7f5ee"))
        elif culture == "greek":
            mantle(rgb("f4f1e6")); k.band(32, 0, 8, 8, 1, rgb("5a8a32"))
            for x in range(32, 64, 2): k.d.point((x, 8), rgb("7aaa42"))
        else: k.rect(20, 20, 8, 12, rgb("241c18")); collar(rgb("f0ead8"), rgb("241c18")); k.rect(23, 24, 2, 5, linen)
    else: k.rect(22, 30, 4, 2, rgb("b9752f"))
    return k.img

def friezes():
    bg, dark, red, green = rgb("d8a352"), rgb("5a3a18"), rgb("b4581c"), rgb("62764a")
    def meander(d):
        d.line([(0, 12), (2, 12), (2, 3), (13, 3), (13, 12), (6, 12), (6, 7), (9, 7)], dark, 2)
        d.line([(9, 12), (15, 12)], dark, 2)
    def wave(d):
        for x in (0, 8):
            d.arc([x, 4, x + 7, 11], 160, 40, rgb("26486e"), 2); d.arc([x + 2, 6, x + 5, 9], 0, 300, rgb("26486e"))
    def glyph(d):
        d.ellipse([2, 2, 6, 6], outline=dark); d.line([(4, 6), (4, 13)], dark); d.line([(2, 8), (6, 8)], dark)
        for y in (3, 6): d.line([(8, y), (10, y - 1), (12, y), (14, y - 1)], dark)
        d.polygon([(8, 13), (11, 9), (14, 13)], outline=dark)
    def lotus(d):
        d.polygon([(8, 10), (4, 3), (7, 6), (8, 2), (9, 6), (12, 3)], red)
        d.line([(8, 10), (8, 14)], dark); d.line([(4, 12), (8, 14), (12, 12)], dark)
    def geometric(d):
        d.rectangle([0, 4, 15, 11], green)
        for x in (0, 8):
            d.line([(x, 11), (x + 4, 5), (x + 8, 11)], bg, 2); d.polygon([(x + 2, 4), (x + 4, 7), (x + 6, 4)], red)
    for name, draw, back in (("greek_meander", meander, rgb("e8e2d0")), ("greek_wave", wave, rgb("e8e2d0")),
                             ("egyptian_hieroglyph", glyph, bg), ("egyptian_lotus", lotus, bg),
                             ("egyptian_geometric", geometric, bg)):
        img = Image.new("RGBA", (16, 16), back); d = ImageDraw.Draw(img); draw(d)
        d.line([(0, 0), (15, 0)], dark); d.line([(0, 15), (15, 15)], dark)
        img.save(f"{A}/textures/block/{name}.png")
        for path, obj in ((f"{A}/blockstates/{name}.json", {"variants": {"": {"model": f"wildwood:block/{name}"}}}),
                          (f"{A}/models/block/{name}.json", {"parent": "minecraft:block/cube_all",
                                                             "textures": {"all": f"wildwood:block/{name}"}}),
                          (f"{A}/models/item/{name}.json", {"parent": f"wildwood:block/{name}"}),
                          (f"{D}/loot_tables/blocks/{name}.json", {"type": "minecraft:block", "pools": [{"rolls": 1,
                              "entries": [{"type": "minecraft:item", "name": f"wildwood:{name}"}]}]})):
            os.makedirs(os.path.dirname(path), exist_ok=True)
            json.dump(obj, open(path, "w"), indent=1)

out = f"{A}/textures/entity/culture"; os.makedirs(out, exist_ok=True)
for culture, fn, regions in (("criollo", criollo, CRIOLLO), ("greek", greek, ("attica", "laconia", "ionia", "macedonia")),
                             ("egyptian", egyptian, ("lower", "upper", "desert", "urban"))):
    for region in regions:
        for v in range(3):
            fn(region, v).save(f"{out}/{culture}_{region}_{v}.png")
    for name in PROFESSIONS:
        job(culture, name).save(f"{out}/{culture}_job_{name}.png")
friezes()

# zombis: piel verdosa, ojos rojos, ropa apagada y sucia
for key in SKINS:
    SKINS[key] = ("6b8a4a", "7a9656", "5d7a40")
for culture, fn, regions in (("criollo", criollo, CRIOLLO), ("greek", greek, ("attica", "laconia", "ionia", "macedonia")),
                             ("egyptian", egyptian, ("lower", "upper", "desert", "urban"))):
    for region in regions:
        for v in range(3):
            img = fn(region, v); r = random.Random(f"z{region}{v}")
            for x in range(img.width):
                for y in range(img.height):
                    c = img.getpixel((x, y))
                    if c[3]:
                        k = 0.55 if r.random() < 0.06 else 0.82
                        img.putpixel((x, y), (int(c[0] * k), int(c[1] * k), int(c[2] * k), c[3]))
            for x in (9, 10, 13, 14):
                img.putpixel((x, 12), (170, 30, 24, 255))
            img.save(f"{out}/zombie_{culture}_{region}_{v}.png")

JOB_ES = ("Armero", "Carnicero", "Cartógrafo", "Clérigo", "Agricultor", "Pescador", "Flechero", "Peletero",
          "Bibliotecario", "Albañil", "Bobo", "Pastor", "Herrero de herramientas", "Herrero de armas")
JOB_EN = ("Armorer", "Butcher", "Cartographer", "Cleric", "Farmer", "Fisherman", "Fletcher", "Leatherworker",
          "Librarian", "Mason", "Nitwit", "Shepherd", "Toolsmith", "Weaponsmith")
BLOCKS = {"greek_meander": ("Friso de meandro", "Meander Frieze"), "greek_wave": ("Friso de olas", "Wave Frieze"),
          "egyptian_hieroglyph": ("Jeroglíficos tallados", "Carved Hieroglyphs"),
          "egyptian_lotus": ("Friso de loto", "Lotus Frieze"),
          "egyptian_geometric": ("Friso geométrico egipcio", "Egyptian Geometric Frieze")}
for lang, i, jobs in (("es_cl", 0, JOB_ES), ("es_es", 0, JOB_ES), ("en_us", 1, JOB_EN)):
    p = f"{A}/lang/{lang}.json"; j = json.load(open(p))
    key = "entity.wildwood.culture_villager"
    j[key] = j[key + ".none"] = ("Aldeano", "Villager")[i]
    j.update({f"{key}.{n}": t for n, t in zip(PROFESSIONS, jobs)})
    j.update({f"block.wildwood.{n}": t[i] for n, t in BLOCKS.items()})
    j["entity.wildwood.culture_zombie_villager"] = ("Aldeano zombi", "Zombie Villager")[i]
    json.dump(j, open(p, "w"), indent=1, ensure_ascii=False)
print("texturas ok")
