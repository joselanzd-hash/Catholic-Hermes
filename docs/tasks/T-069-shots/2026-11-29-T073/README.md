# Capturas T-073 desde el teléfono · 29-nov-2026

APK: `Catholic1-prueba-T073.apk`, SHA-256 verificado `54040934b5720502ef48d2288b3937bbe742910e2e047784e4b629e054072142`. Instalada con `adb install -r` sin desinstalar, conservando datos. `versionName=2.0.1`.

Dispositivo: motorola edge 60, 1220×2712, fuente del sistema al 130 %. Día/Noche son el **modo de la app** (Ajustes › Aparência), no el del sistema. Las imágenes están reducidas al 60 % (732×1627). Todas se tomaron con la app en primer plano, sin escritorio ni otras apps abiertas; se revisaron antes de subirlas.

## Lo que se ve raro

1. **Barra de estado en Día:** sobre el banner azul los iconos siguen siendo **oscuros**, tanto con «Cor dos ícones da barra: Litúrgico» (`dock-liturgico-dia.png`) como con «Do tema» (`dock-tema-dia.png`). Contrastan mal con el azul. Sobre el fondo marfil, al desplazar, sí son oscuros y legibles (`inicio-300-dia.png`, `orar-300-dia.png`). Ningún texto aparece debajo de la hora.
2. **Barra de estado en Noche:** iconos claros sobre el banner y legibles (`inicio-top-noche.png`, `dock-liturgico-noche.png`, `dock-tema-noche.png`).
3. **Hoja de Apariencia al fondo:** en Día, el último control («Maior contraste») queda **parcialmente bajo la barra de gestos** (`apariencia-fondo-dia.png`); en Noche se ve entero (`apariencia-fondo-noche.png`).
4. **Noticias sin conexión:** con modo avión activo se muestran noticias guardadas de Vatican News, pero **no aparece ningún aviso de «sin conexión»** (`noticias-sin-conexion-dia.png` / `-noche.png`).
5. **Diario vacío:** estado vacío con ilustración y tres sugerencias; correcto (`diario-dia.png` / `-noche.png`).
6. **Búsqueda sin resultados:** «zzzz» muestra «Sem resultados / Tente outra palavra.» sin teclado ni burbujas (`busqueda-vacia-dia.png` / `-noche.png`).
7. **Cabeceras de detalle:** en Confesión y Búsqueda la flecha de volver no pisa el logo ni el título (`confesion-cabecera-*`, `busqueda-cabecera-*`).
8. **Final de lista larga:** no se ve franja rara bajo el dock (`final-lista-dia.png` / `-noche.png`).
9. **Idiomas:** las etiquetas en portugués y en inglés caben al 130 % en el dock y en Ajustes (`idioma-en-dia.png`, `idioma-en-explorar-dia.png`; el portugués está representado en el resto de capturas).

No se ejecutaron tests.
