# Wildwood Chronicles

Mod para Minecraft 1.20.1 (Forge): fauna de Irlanda y Chile en bosques vivos.

**Estado:** 0.7.1 (madrigueras, refugios, cavidades, telarañas, insectos y aldeas de palafitos). 35 especies, 12 biomas, plantas, árboles y palafitos. Primera versión, pendiente de pruebas.

**Necesita TerraBlender** para 1.20.1 (Forge) en la carpeta `mods`.

## Compilar y probar

    Windows:      gradlew.bat runClient
    Linux/macOS:  ./gradlew runClient

Crea un **mundo nuevo** y usa `/locate biome wildwood:valdivian_temperate_rainforest` o `/locate structure wildwood:palafito`.

Lista de pruebas:

1. Cada especie con su huevo generador (pestaña de huevos).
2. Los 12 biomas con `/locate biome`.
3. Rendimiento con F3 en un bosque denso.
4. Con Alex's Mobs y Wolfwalkers instalados.

Densidad y regiones: `config/wildwood-common.toml`.

## Compilación automática

Cada subida a GitHub compila el mod (pestaña **Actions**). Si sale bien, el .jar queda en el artefacto `wildwood-jar`.

## Créditos

Tobal Studio. Todos los derechos reservados.

## Grecia y Egipto antiguos

Cuatro regiones por civilización, cada una como ciudad y como aldea, más yacimientos especiales y ruinas.

| | Grecia | Egipto |
|---|---|---|
| Ciudades | `greek_attica`, `greek_ionia`, `greek_laconia`, `greek_macedonia` | `egyptian_lower`, `egyptian_upper`, `egyptian_desert`, `egyptian_urban` |
| Aldeas | las mismas con `_village` | las mismas con `_village` |
| Especiales | `greek_acropolis`, `greek_port` | `egyptian_necropolis`, `egyptian_fortress`, `egyptian_oasis`, `egyptian_landing` |
| Ruinas | `greek_ruins` | `egyptian_ruins` |

Probar con `/locate structure wildwood:<nombre>`. Regenerar con `python3 tools/generate_greece.py`, `generate_egypt.py` y `generate_murals.py`.

Por probar en el juego: orientación y desnivel de puertos, embarcaderos y acrópolis; profesiones de los aldeanos al cargar.
