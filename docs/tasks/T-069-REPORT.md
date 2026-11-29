# T-069 · capturas del teléfono para T-073 (29-nov-2026)

Se recibió el buzón de `origin/CatholicGPT` y se cumplió primero la lista de capturas de T-073.

## APK y dispositivo

- `Catholic1-prueba-T073.apk`, 114.371.611 bytes.
- SHA-256 verificado: `54040934b5720502ef48d2288b3937bbe742910e2e047784e4b629e054072142`.
- Instalada con `adb install -r`, sin desinstalar; se conservaron los datos. `versionName=2.0.1`.
- Motorola edge 60, 1220×2712, fuente del sistema al 130 %. Día/Noche = modo de la app.

## Entrega

34 capturas al 60 % (732×1627) en `docs/tasks/T-069-shots/2026-11-29-T073/`, con README de hallazgos. Cubren Inicio y Orar (arriba y ~300 dp), los dos estados del color de iconos de la barra, licencias y su lector, búsqueda vacía y con resultados, diario vacío, noticias en modo avión, Mi camino, cabeceras de Confesión y Búsqueda, hoja de Apariencia al fondo y final de lista larga, en Día y Noche. Añadidas capturas extra en inglés para comprobar que las etiquetas caben al 130 %.

## Hallazgos principales

1. En Día los iconos de la barra de estado son oscuros sobre el banner azul, tanto con «Litúrgico» como con «Do tema»; el contraste es bajo. Sobre el marfil, al desplazar, son legibles. En Noche son claros sobre el banner.
2. En Día, el último control de la hoja de Apariencia («Maior contraste») queda parcialmente bajo la barra de gestos; en Noche se ve completo.
3. Con modo avión, Noticias muestra artículos guardados sin aviso de «sin conexión».
4. El resto de estados revisados (diario vacío, búsqueda sin resultados, cabeceras, final de lista y etiquetas PT/EN) no presentan recortes ni solapes visibles.

Sin tests: el buzón lo reserva para después del aviso de integración de T-073.

## Tanda corta sobre la 2.0.2 (29-nov, tarde)

Instalada la APK oficial `Catholic-Hermes-2.0.2.apk` con `adb install -r`, sin desinstalar (SHA-256 `008e8133…aabd2c6`, `versionName=2.0.2`). Repetidas solo las capturas que pide `T-069-REVIEW.md`, en `docs/tasks/T-069-shots/2026-11-29-v202/`: `inicio-top`, `inicio-300` y `orar-300` de Día y Noche, `mi-camino-noche`, `apariencia-fondo-dia` y una ficha de santo con la barra compacta visible. Todas al 60 %, revisadas una a una, sin escritorio ni apps ajenas.

- **Punto 1 corregido:** en Día los iconos de la barra de estado sí son claros sobre el banner azul; sobre el marfil al desplazar son oscuros. Lo que se anotó antes era un error de lectura de la captura.
- La hoja de Apariencia deja «Mayor contraste» por encima de la barra de gestos.
- La barra compacta de la ficha muestra el logotipo Catholic1 y el título sin solapes.
- Mi camino de Noche conserva la tarjeta destacada cálida y la pestaña activa en marfil.

Sin tests (regla 11).
