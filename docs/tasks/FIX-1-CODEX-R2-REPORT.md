# FIX-1 · Rama 2 — Report de cierre (bloqueantes de interfaz)

Rama: `ext/fix-ui-blockers`
Fecha: 2026-12-06
Alcance: los 7 bloqueantes visuales/UX de `docs/tasks/FIX-1-CODEX.md` (ruta 2), en ES/EN/PT, a 360×780 con 130 % de texto y en horizontal.

## Estado por bloqueante

1. **Explorar sin Santos ni Confesión — cerrado.**
   - `MoreScreen.kt`: `InnerLifeTags` pasa de `nav_my_path` a `nav_confession`; se añade `discoverExtra` para `nav_saints`; `readMore` se lee de todas las secciones (no solo de los leftovers) y `remainingLeftovers` excluye las etiquetas ya enrutadas (`nav_plans`, `nav_scripture_study`, `nav_saints`).
   - Vertical: grupos `Descubre`, `Santos`, `Leer más`, `Vida interior`, `Iglesia cerca de ti`, `Ajustes` y `Otros`.
   - Horizontal: mismos grupos en `LazyVerticalGrid`, con `Santos` y `Vida interior` incluidos.
   - Sin duplicados: las etiquetas con casa propia no se repiten en `Otros`.

2. **Versiones de la Biblia sin banner — cerrado.**
   - `VersionsView` en `BibleScreen.kt` usa `AppDetailHeader(title = …, assetPath = "heroes/lumen/bible.jpg", titleTag = "versions_title")` y un `LazyColumn` con solo el inset inferior.
   - Capturas: `app/build/screenshots/bible/versions_lumen_{light,dark}_{es,pt}_scale_130_w360_h780.png`.

3. **PT «coroinha(s)» — cerrado en la app.**
   - `DevotionSpec.kt`: `Mercy`/`other` usan «Terço da Divina Misericórdia» y «Partes do terço»; no quedan los nombres cortos «Coroinha»/«Passos da coroinha».
   - `ChapletUi.kt`: «Outros terços», «Buscar terço», «Nenhum terço corresponde.».
   - `RosaryScreen.kt`: «Sobre este terço», «Ver outros terços».
   - `PrayersAndNovenasScreen.kt`: «Outros terços».
   - `ReligiousOrdersData.kt`: `office_monaguillo` PT → «Servidor de altar».
   - `novenas/index.json` y `novenas/provenance/p2.json`: «os servidores de altar», «catequistas e servidores de altar», «diáconos, servidores de altar, pedreiros».
   - `grep` en `app/src/main` (`*.kt`, `*.json`): **0 coincidencias** de `coroinha`.
   - Docs de auditoría/tareas conservan el término como cita del hallazgo; la fuente pública `santa-rita-coronilla.txt`, `rosary.md` y `LANDSCAPE.md` ya usan «Terço».

4. **Primeros pasos: fuentes localizadas — cerrado en código.**
   - `BeginnerJourneyScreen.kt`: `sources` por idioma (ES «Jn 1,35-39», «CEC», «CIC»; PT «Jo 1,35-39», «CIC», «Código de Direito Canônico»; EN con el equivalente) y pie «Fuentes:» / «Sources:» / «Fontes:».
   - El compilación principal y de tests pasa. Captura dedicada generada: `app/build/screenshots/beginner/es_sources.png` y `pt_sources.png` (360×780, 130 %), con «Fuentes: Jn 1,35-39» / «Fontes: Jo 1,35-39» legibles y la fila «Consultar la fuente» presente.

5. **Confesión — cerrado.**
   - `ConfessionScreen.kt`: «Terminar y borrar» solo se dibuja si `draft.selected.isNotEmpty() || draft.notes.isNotBlank()`; el estado vacío de «Mi lista» se muestra completo.
   - Pestañas con `allowTwoLines = true` para «Sacramento» a 130 % en 360 dp, sin cambiar el nombre.
   - `SecureWindow` (FLAG_SECURE) en `ConfessionScreen` y en `HabitsAndVirtuesScreen` cuando está abierto el registro de tentaciones.
   - Captura real del diálogo de borrado: `ConfessionScreenshotTest` ya no iguala la captura a la lista; captura `erase_dialog`.
   - Tests: `ConfessionInteractionTest.eraseDoesNotPersistPrivateData` y `ConfessionInteractionTest.eraseRequiresPrivateDataAndEmptyListIsComplete` pasan.
   - Capturas: `app/build/screenshots/confession/catholic1_light_*`, `catholic1_dark_*`, `catholic1_*_pt_*`, `catholic1_*_320_130_*`, `catholic1_*_360_130_sacrament.png` (incluye `erase_dialog`, `pt_list`, `pt_erase_dialog`).

6. **Recordatorios: no decir «activos» sin avisos del sistema — cerrado en texto.**
   - `RemindersScreen.kt`: con `notificationGranted == false`, el resumen usa «N programados · actívalos para que suenen» (ES/EN/PT) y, con cero, «Ningún recordatorio programado» en lugar de «Ningún recordatorio activo».
   - Sin test dedicado en esta tanda; el cambio es de resumen UI y está en la ruta compilada.

7. **Privacidad de las tentaciones — cerrado en texto.**
   - `HabitsAndVirtuesScreen.kt`: la nota de la página de tentaciones añade «salvo que exportes una copia de seguridad» / «except if you export a backup» / «salvo que exporte uma cópia de segurança».
   - `SecureWindow` también cubre la apertura del registro de tentaciones.
   - Sin test dedicado en esta tanda; el cambio es de texto y de protección de ventana.

## Tests ejecutados

- `./gradlew :app:compileDebugKotlin :app:compileDebugUnitTestKotlin` → **BUILD SUCCESSFUL** (tras todos los cambios).
- `MoreScreenPortraitCompletenessTest` (360×780) → **PASS**: recorre las 27 etiquetas de `MoreScreenTestData` y, en un segundo barrido, las secciones reales de `MainApp` (`moreSections`, ahora interna), comprueba visibilidad por desplazamiento en ambos.
- `MoreScreenLandscapeCompletenessTest` (891×411) → **PASS**: mismo barrido en horizontal.
- `ConfessionInteractionTest.eraseDoesNotPersistPrivateData` → **PASS**.
- `ConfessionInteractionTest.eraseRequiresPrivateDataAndEmptyListIsComplete` → **PASS**.
- `ConfessionScreenshotTest` (CATHOLIC1 × día/noche) → **BUILD SUCCESSFUL**; incluye `erase_dialog`, `pt_list`, `pt_erase_dialog`, `320_130_*`, `360_130_sacrament`.
- `BibleAreaScreenshotTest` (estados `versions`) → **BUILD SUCCESSFUL** con ES/PT día/noche a 360×780 y 130 %.
- `ExploreScreenshotTest` (escenario `more`) → **BUILD SUCCESSFUL** para ES/PT día/noche (4 capturas).
- `BeginnerJourneyScreenshotTest` (ES/PT, 360×780, 130 %) → **PASS** con `es_sources.png` y `pt_sources.png` (captura del paso 1 y del pie de fuentes).

**Pendiente de entorno:** `AppNavigationTest` no completa en esta máquina. El stack muestra que se queda en la espera ancha de la Biblioteca (`AppNavigationTest.kt:118-121`): `performScrollToNode` de `bible_book_directory` a `book_item_gen`, no en la pantalla Más. Es un problema de esa prueba de navegación ancha, previo a los cambios de Más/Confesión; los tests dirigidos de Más/Confesión y los barridos reales de `MoreScreen` sí pasan. No se presenta como prueba verde.

## Capturas generadas

- `app/build/screenshots/explore/more_light.png`, `more_dark.png`, `more_light_pt.png`, `more_dark_pt.png` (411×891; ES/PT día/noche).
- `app/build/screenshots/confession/catholic1_light_*.png`, `catholic1_dark_*.png`, `catholic1_*_pt_*.png`, `catholic1_*_320_130_*.png`, `catholic1_*_360_130_sacrament.png`.
- `app/build/screenshots/bible/versions_lumen_light_es_scale_130_w360_h780.png`, `versions_lumen_dark_es_scale_130_w360_h780.png`, `versions_lumen_light_pt_scale_130_w360_h780.png`, `versions_lumen_dark_pt_scale_130_w360_h780.png`.
- `app/build/screenshots/beginner/es_sources.png`, `pt_sources.png` (primeros pasos, 360×780, 130 %).

## No tocar (confirmado)

No se modificaron: nombres cortos del dock ni de títulos al 130 %, «Rota» en PT, el saludo de Inicio, los emojis de los widgets, «Ritual de la noche» ni el orden de Inicio. Tampoco se tocaron contenidos/auditorías de A-01–A-03, A-10, A-15 ni el contenido de `confession/*`; los cambios de Confesión son solo los de interfaz de esta rama (botón, pestañas, FLAG_SECURE y captura del diálogo).

## Notas

- El cambio de `SecureWindow` sigue el patrón de `BackupSheet.kt`: añade `FLAG_SECURE` y lo limpia al salir si la ventana no lo tenía ya.
- Los tests de completitud son independientes del idioma: usan test tags, no títulos traducidos, y fallarían si se pierde una entrada.
- La captura de `ConfessionScreenshotTest` confirma que el diálogo de borrado es una captura distinta de la lista; la aserción de la pestaña «Sacramento» a 130 % en 360×780 pasa.
