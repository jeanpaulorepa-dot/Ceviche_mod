# Ceviche Peruano Mod (Forge 1.20.1)

Mod de fans: limonero, ceviches con efectos y el **Ceviche de 50 soles**, que sube tu vida maxima
1 corazon permanente por plato (de 10 hasta un tope de 20 corazones).

## Compilar
GitHub Actions: sube esta carpeta a un repositorio nuevo, crea el workflow y descarga el .jar de *Artifacts*.
O en tu PC con JDK 17: copia `src/` dentro del MDK de Forge 1.20.1 y ejecuta `gradlew build`.

## Recetas (todas sin forma, en mesa de crafteo salvo las de coccion)
| Item | Receta |
|------|--------|
| Semillas de limon x2 | semillas de trigo + tinte verde lima |
| Cebolla roja x2 | remolacha + tinte morado |
| Aji limo x2 | tinte rojo + tinte amarillo |
| Sal de mar | alga (kelp) en horno |
| Camote x2 | zanahoria + papa |
| Camote sancochado | camote en horno / ahumador / fogata |
| Choclo x2 | trigo + tinte amarillo |
| Canchita | choclo en horno / ahumador / fogata |
| Pescado apanado | bacalao crudo + trigo |
| Chicharron de pescado | pescado apanado en horno / ahumador / fogata |
| Pota | la sueltan los calamares (y calamares luminosos) al morir |
| Ceviche de pescado | bol + bacalao + limon + cebolla roja + aji limo + sal + camote sancochado + canchita |
| Ceviche de chicharron con pescado | lo mismo + chicharron de pescado (ademas del bacalao) |
| Ceviche de pota | bol + pota + limon + cebolla roja + aji limo + sal + camote sancochado + canchita |
| **Ceviche de 50 soles** | ceviche de chicharron + bloque de diamante + bloque de oro + bloque de hierro + manzana de oro |

Limonero: planta las semillas en tierra labrada con luz; 8 etapas, acepta harina de hueso. Maduro suelta 1-3 limones y semillas.

## Efectos
| Plato | Efectos |
|-------|---------|
| Pescado | Velocidad I (90s), Gracia del delfin (60s) |
| Chicharron con pescado | Fuerza I (90s), Resistencia I (60s) |
| Pota | Respiracion acuatica (3m), Vision nocturna (2m) |
| 50 soles | Absorcion II (2m), Regeneracion II (30s) + **+1 corazon permanente** |

Los corazones se guardan por jugador, se conservan al morir y al reconectar. Con 20 corazones el plato ya no se puede comer.

## Texturas
Estan en `src/main/resources/assets/ceviche/textures/item/` (128x128, fondo transparente).
Los 3 ceviches y el limon usan fotos reales; el resto son ilustraciones.
Para cambiar cualquiera: pon tu foto en `fotos/` con el nombre del item y ejecuta `python convertir_fotos.py`
(necesita Python y `pip install pillow`), o reemplaza el PNG con el mismo nombre. Luego recompila.
