# Wildwood Chronicles

Mod para Minecraft 1.20.1 (Forge): fauna de Irlanda y Chile en bosques vivos.

**Estado:** 0.1.0, etapa 1 (ciervo rojo y pudú).

## Compilar y probar

Requiere JDK 17 e internet la primera vez.

    Windows:      gradlew.bat runClient
    Linux/macOS:  ./gradlew runClient

Para generar el .jar: `gradlew build` (queda en build/libs).

Prueba en un mundo creativo:

    /summon wildwood:red_deer
    /summon wildwood:pudu

- El ciervo sigue el trigo y las manzanas; el pudú huye del jugador y sigue bayas dulces y manzanas.
- Los modelos son provisionales (forma de vaca); los definitivos llegan en la etapa 2.
- Todavía no hay aparición natural ni biomas (etapa 4), así que las reglas de lobos aún no tienen efecto.

## Compilación automática

Cada subida a GitHub compila el mod (pestaña **Actions**). Si sale bien, el .jar queda en el artefacto `wildwood-jar`.

## Créditos

Tobal Studio. Todos los derechos reservados.
