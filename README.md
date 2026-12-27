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
