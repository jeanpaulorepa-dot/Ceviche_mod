#!/usr/bin/env python3
"""
Convierte fotos reales en texturas para el mod de ceviche.

USO
  1. Instala Python 3 y Pillow:   pip install pillow
  2. Pon tus fotos en la carpeta  fotos/  con el NOMBRE del item, por ejemplo:
         fotos/ceviche_pescado.jpg
         fotos/ceviche_chicharron.png
         fotos/ceviche_pota.webp
         fotos/ceviche_50_soles.jpg
         fotos/limon.jpg  ...
  3. Ejecuta:   python convertir_fotos.py
     (opcional) python convertir_fotos.py --tam 256        -> mas resolucion
     (opcional) python convertir_fotos.py --sin-mascara    -> no recorta en circulo

Hace: recorte cuadrado centrado, recorte circular suave (para quitar el fondo de
platos vistos desde arriba) y guarda el PNG en la carpeta de texturas del mod.
Si tu PNG ya tiene fondo transparente, no le aplica mascara.
Despues vuelve a compilar el mod.
"""
import sys
from pathlib import Path
from PIL import Image, ImageDraw, ImageFilter

NOMBRES = [
    "ceviche_pescado", "ceviche_chicharron", "ceviche_pota", "ceviche_50_soles",
    "limon", "semillas_limon", "cebolla_roja", "aji_limo",
    "pescado_apanado", "chicharron_pescado", "pota",
]
AQUI = Path(__file__).resolve().parent
FOTOS = AQUI / "fotos"
SALIDA = AQUI / "src" / "main" / "resources" / "assets" / "ceviche" / "textures" / "item"
EXT = (".png", ".jpg", ".jpeg", ".webp", ".bmp")


def procesar(ruta, nombre, tam, mascara):
    im = Image.open(ruta).convert("RGBA")
    ya_transparente = im.getchannel("A").getextrema()[0] < 250
    w, h = im.size
    lado = min(w, h)
    x0, y0 = (w - lado) // 2, (h - lado) // 2
    im = im.crop((x0, y0, x0 + lado, y0 + lado)).resize((tam * 4, tam * 4), Image.LANCZOS)
    if mascara and not ya_transparente:
        m = Image.new("L", im.size, 0)
        margen = int(tam * 4 * 0.04)
        ImageDraw.Draw(m).ellipse((margen, margen, tam * 4 - margen, tam * 4 - margen), fill=255)
        m = m.filter(ImageFilter.GaussianBlur(tam * 4 * 0.006))
        im.putalpha(m)
    im = im.resize((tam, tam), Image.LANCZOS)
    SALIDA.mkdir(parents=True, exist_ok=True)
    destino = SALIDA / f"{nombre}.png"
    im.save(destino)
    print(f"OK  {ruta.name}  ->  {destino.name} ({tam}x{tam})")


def main():
    tam = 128
    if "--tam" in sys.argv:
        tam = int(sys.argv[sys.argv.index("--tam") + 1])
    mascara = "--sin-mascara" not in sys.argv
    if not FOTOS.exists():
        FOTOS.mkdir()
    hechas = 0
    for nombre in NOMBRES:
        for ext in EXT:
            ruta = FOTOS / f"{nombre}{ext}"
            if ruta.exists():
                procesar(ruta, nombre, tam, mascara)
                hechas += 1
                break
    if hechas == 0:
        print("No encontre fotos. Ponlas en la carpeta 'fotos' con estos nombres (sin importar la extension):")
        for n in NOMBRES:
            print("   ", n)
    else:
        print(f"\nListo: {hechas} textura(s). Vuelve a compilar el mod.")


if __name__ == "__main__":
    main()
