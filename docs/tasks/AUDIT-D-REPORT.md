# Auditoría D — comprobaciones mecánicas · 6-dic-2026

Rama: `ext/audit-d-hermes` (fork). Base: `origin/CatholicGPT` @ `473d169e`.
Alcance: solo lectura. No se modificó código ni contenido de la app. Los scripts son de análisis y viven fuera del repo (`$TMPDIR/auditd/`).

## Método

- **Enlaces:** se extrajeron 828 URL únicas de `assets/**/*.json` (excepto `bible*`, `xref` y `piper`) y de `java/**/*.kt` (`"https://…"`). Se descartaron 13 plantillas con `${…}`/`$repo` (no son URL reales) y las rutas de plantilla de la API. Cada una con HEAD y GET de respaldo, 2 reintentos, timeout 8/20 s, 10 hilos. Resultado: **818 OK (98.8 %)**, 10 anómalas.
- **Referencias bíblicas:** se escanearon 10.961 strings de `assets/courses`, `questions`, `plans` y `chaplets` (1.468 candidatos, 1.398 únicos). Se validaron contra `bible/bible_es.json` (73 libros), con rangos de capítulo y versículo y conversión de Salmos según `PsalmNumbering.kt`.
- **Catecismo:** regex `CIC n` / `CEC n`, incluyendo rangos `a–b` y listas separadas por comas.
- **Ortografía:** 1.035 llamadas literales `pick("…","…","…")` y 159 cadenas de `widget_strings.xml`/valores de interfaz, en ES, EN y PT. Se aplicaron detectores de espacios dobles/bordes, puntuación, comillas mixtas, repetición de palabras y errores frecuentes; sin diccionario externo, por lo que las erratas sutiles quedan para revisión humana.
- **Duplicados:** 668 títulos/keys (262 novenas, 215 santos, 93 devociones, 55 coronillas, 43 oraciones), normalización minúsculas/acentos y comparación por tipo y por idioma.
- **Imágenes:** 533 archivos en 9 carpetas, dimensiones con Pillow, pesos en disco y comparación con los `credits.json` de `saints`, `devotions`, `chaplets` y `orders`.

## 1. Enlaces

**Recuento:** 828 únicas · 818 OK · 10 anómalas (400 x4 API, 403 x1 anti-bot, 404 x2, 1 error de red).

| id | Gravedad | Archivo y clave | Problema | Evidencia | Propuesta |
|---|---|---|---|---|---|
| D1-01 | M | `java/.../widget/ClockWeather.kt` — `forecast`, `geocoding` | HEAD devuelve 400 porque son APIs que exigen query/POST; no son páginas navegables | `https://api.open-meteo.com/v1/forecast` y `.../geocoding-api.../v1/search` → 400 en HEAD; el código las usa con parámetros | No es enlace roto. Marcar como endpoint API, no como URL pública en el informe |
| D1-02 | M | `java/.../location/ParishFinder.kt` — `kumi`, `private.coffee`, `overpass-api.de` | 400/406 en HEAD: Overpass exige POST/interpreter; no responde bien a HEAD | 400 en `kumi` y `private.coffee`; 406 en `overpass-api.de` | No es enlace roto. Documentar que es API POST |
| D1-03 | L | `assets/devotions/images/credits.json` — publicación de Facebook | 400 por anti-bot; no concluyente | `facebook.com/calimaya04031824/...` → 400 | Revisar manualmente; si está muerto, sustituir por fuente estable |
| D1-04 | L | `java/.../screens/BeginnerJourneyScreen.kt` y `MassBeginnerGuide.kt` — USCCB | 403 anti-bot; la página puede existir | `usccb.org/prayer-and-worship/the-mass/order-of-mass` → 403 GET | Revisar en navegador; si bloquea bots, no es defecto |
| D1-05 | **A/M** | `assets/orders/credits.json` — `carmelitas-caridad-vedruna-ccv` | 404 y certificado SSL inválido; dominio retirado o mal enlazado | `http://www.vedruna.org/fr/index.htm` → 404; `https://www.vedruna.org/` → certificado con hostname incorrecto | Sustituir por URL institucional viva o quitar la referencia; anotar en credits |
| D1-06 | M | `java/.../repository/RosaryMysteryReflections.kt` — `sourceUrl` | `https://www.vatican.va/content/` es base, no artículo: 404 | Base + `sourcePath` produce rutas válidas, pero la raíz 404 | No es fallo de cada cita; revisar que las rutas concretas existan. La raíz no debe citarse como artículo |
| D1-07 | M | `assets/novenas/provenance/new-c.json` — PDF de Aparecida | Error de red/DNS; no verificable | `ceparms.xaverianos.org/images/PDF/Novena-de-Nossa-Senhora-aparecida.pdf` → fallo de conexión | Reintentar/ buscar copia en Web Archive; anotar si no resuelve |

**Sin fallos de enlace en:** 407 Commons (incluidas las de `Ca' Rezzonico` e `Inca's`, que salieron 404 por una URL truncada con apóstrofo en el primer barrido y correctas al rehacer la extracción), 17 vatican.va concretas, 24 upload.wikimedia.org y el resto de dominios.

## 2. Referencias bíblicas

**Recuento:** 1.468 apariciones / 1.398 únicas · **0 inválidas**.

Los 13 casos que el primer parser marcó no son citas bíblicas inválidas:

| Caso | Resolución |
|---|---|
| `Judas 3` (deeper-a, item 44) | `Judas 1:3` por convención de un solo capítulo; válido |
| `Primera carta a los corintios 44` (2 apariciones) | Es **1 Clemente 44**, no 1 Corintios; 1 Corintios no está en esa cita |
| `Homilías sobre Mateo 50,4` (6 apariciones) | Homilía 50, punto 4 de Juan Crisóstomo, no Mateo 50:4 |
| `Homilías sobre Mateo 72,3` (4 apariciones) | Homilía 72, punto 3 |
| `Homilías sobre Mateo 72,1` (2 apariciones) | Homilía 72, punto 1 |

Se comprobaron también `Ps 119:89-176`, `Gen 3:15`, `Ex 19:1-20:17`, `Is 52:13-53:12`, `Lc 24:44-49` y los rangos de varias capas; todas resolvieron dentro de `bible_es.json`. No se detectaron capítulo/versículo fuera de rango ni libro inexistente.

## 3. Referencias del Catecismo

**Recuento en `app/src/main`:** 1.533 apariciones / 403 números distintos; **0 fuera de 1–2865**. En tests hay 9 apariciones, incluido el `CIC 9999` intencional de `GlobalSearchIndexTest.kt` como caso negativo; en informes/docs hay 368 apariciones, también con ese 9999 falso. Sin problemas en contenido.

## 4. Ortografía y erratas de interfaz

**Recuento:** 1.035 `pick` + 159 cadenas de widget = 1.194. **0 erratas evidentes, 0 palabras repetidas, 0 comillas mixtas, 0 dobles puntos/comas.** Se detectan 3 tipos de ruido de falso positivo:

| id | Gravedad | Archivo y clave | Problema | Evidencia | Propuesta |
|---|---|---|---|---|---|
| D4-01 | L | `res/values*/widget_strings.xml` — `widget_clock_temperature` | Espacio doble en el formato de temperatura | `'%1$s  %2$d%3$s'` en values, values-es y values-pt | Confirmar si son dos espacios intencionales; si no, bajar a uno |
| D4-02 | — | `BibleScreen.kt`, `CatechismScreen.kt`, `ChapletUi.kt`, `ScriptureStudyScreen.kt`, `SpiritualLifeScreen.kt` | Espacios finales antes de interpolación; no son errores visuales | `'Capítulo anterior: '`, `'${s.total} ${…}'` | No tocar; son placeholder |
| D4-03 | — | `AppUpdateSheet.kt` — espacio antes de `y` tras `${mb(…)}` | Falso positivo del detector | `'Libre unos ${mb(…)} y vuelve…'` | No tocar |

Los 111 puntos finales cortos son oraciones/label con punto, no títulos; no hay títulos con punto final. No hay `values-en`: el inglés está en `values` por defecto, y ES/PT tienen sus propios `widget_strings`.

## 5. Duplicados

**Recuento:** 668 títulos/keys · **0 duplicados reales**. Las coincidencias exactas son la misma novena en ES/PT o la misma entry en `details` y `text-overrides` (no son devociones duplicadas). Tres pares casi idénticos (≥0.92) son distinciones legítimas:

| Par | Por qué no es duplicado |
|---|---|
| `Novena a Nuestra Señora de las Gracias` / `… de la Altagracia` | dos devociones distintas |
| `São Mateus Apóstolo` / `São Matias Apóstol` | grafías de dos santos distintos |
| `Holy Name of Jesus Novena` / `Holy Face of Jesus Novena` | dos misterios/devociones distintas |

## 6. Ids y nombres con erratas

| id | Gravedad | Archivo y clave | Problema | Evidencia | Propuesta |
|---|---|---|---|---|---|
| D6-01 | L | `novenas/index.json` — `novena-al-santo-nino-de-atocha` | Título con mayúsculas raras en las tres lenguas: «Novena Al Niño De Atocha» | `title.es/en/pt` | `Novena al Niño de Atocha` |
| D6-02 | M (a revisar) | `novenas/index.json` — `novena-de-alguinaldos` | El id no coincide con el artículo del título («Novena de Aguinaldos»); posible faltante de «los» o distinto id canónico | `id=novena-de-alguinaldos`, `title.es='Novena de Aguinaldos'` | Confirmar convención; no cambiar id sin coordinar |
| D6-03 | L | `novenas/index.json` — `novena-al-espiritu-santo-pentecostes` | El id mezcla «Espíritu Santo» y «Pentecostés»; el título ES sí, EN/PT añaden subtítulo | `title.es='Novena al Espíritu Santo Pentecostés'` | No es errata grave; revisar si el id debe ser `...-pentecostes` |

## 7. Imágenes

**Recuento:** 533 imágenes en 9 carpetas · 43.3 MB en total · **0 imágenes ilegibles** · **0 con lado >1600 px**.

**20 más pesadas (bytes / px):**

| Archivo | Bytes | Dimensión |
|---|---:|---|
| `heroes/lumen/begin.jpg` | 364.019 | 1080×1350 |
| `heroes/lumen/history.jpg` | 336.578 | 1077×1400 |
| `heroes/mysteries/glorious_5_coronation.jpg` | 331.310 | 1052×1400 |
| `heroes/mary_statue.jpg` | 314.241 | 960×1411 |
| `heroes/lumen/saints.jpg` | 285.291 | 1080×1181 |
| `chaplets/images/fe-coronilla.jpg` | 283.881 | 905×900 |
| `heroes/lumen/john.jpg` | 271.968 | 1080×1436 |
| `devotions/images/cristo_de_medinaceli.jpg` | 269.406 | 730×1000 |
| `heroes/cathedral_dome.jpg` | 269.323 | 960×703 |
| `heroes/viacrucis/station_07.jpg` | 268.198 | 801×860 |
| `heroes/viacrucis/station_14.jpg` | 268.017 | 768×830 |
| `heroes/viacrucis/station_02.jpg` | 266.553 | 793×800 |
| `heroes/viacrucis/station_08.jpg` | 266.082 | 724×860 |
| `heroes/viacrucis/station_03.jpg` | 265.121 | 854×860 |
| `heroes/viacrucis/station_09.jpg` | 264.719 | 774×890 |
| `heroes/viacrucis/station_11.jpg` | 264.238 | 724×830 |
| `heroes/viacrucis/station_06.jpg` | 263.397 | 802×830 |
| `heroes/mysteries/sorrowful_4_carrying.jpg` | 262.822 | 1001×1400 |
| `heroes/viacrucis/station_12.jpg` | 261.856 | 704×830 |
| `heroes/mysteries/luminous_1_baptism.jpg` | 261.676 | 975×1400 |

**Sin entrada en `credits.json`:** 110 imágenes.
- `orders`: 37 de 97 (ids como `salesianos-sdb`, `opus-dei`, `jesuitas-sj`, `adoratrices-asc`).
- `heroes/lumen`: 24; `heroes/mysteries`: 21; `heroes/viacrucis`: 14; `heroes`: 8 — **no existe `credits.json` en esas carpetas**.
- `brand`: 6 (logos/banners) — tampoco hay `credits.json`.
- `saints/images` (215), `devotions/images` (93) y `chaplets/images` (55): todas con entrada.

No se detectaron imágenes de más de 1600 px; la más grande es 1436 px de alto (`heroes/lumen/john.jpg`).

## Resumen

| Parte | Puntos | Fallos | Notas |
|---|---:|---:|---|
| 1 Enlaces | 10 anómalas | 2 404 confirmados (Vatican base, Vedruna) + 1 red | 7 API/anti-bot no concluyentes |
| 2 Biblia | 1.468 candidatos | 0 | 13 falsos positivos aclarados |
| 3 Catecismo | 1.533 en app main | 0 | 9999 es fixture de test |
| 4 Ortografía | 1.194 cadenas | 1 espacio doble (L) | resto falso positivo |
| 5 Duplicados | 668 títulos | 0 | 3 pares distinciones legítimas |
| 6 Ids/nombres | 3 casos | 1 L, 1 M a revisar, 1 L | ver tabla |
| 7 Imágenes | 533 | 0 >1600; 110 sin créditos | 110 = 37 orders + 73 heroes + 6 brand |
