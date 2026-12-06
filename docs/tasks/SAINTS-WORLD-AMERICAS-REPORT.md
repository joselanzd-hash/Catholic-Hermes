# Santos del mundo · América y Brasil (Chaty)

## Entrega parcial 1 · 10 fichas (6-dic-2026)

Rama `ext/saints-world-americas`, base `origin/CatholicGPT` 7fc96aef. Se entrega el prefijo de la lista: cinco canonizaciones recientes, Argentina, Chile y Colombia. Pendientes Ecuador, Perú, Guatemala, El Salvador, México, Paraguay/Río de la Plata, Brasil y Norteamérica/Hawái, más los candidatos necesarios hasta 30–35 fichas. La galería no sustituye al Calendario Romano General. La UI, carga del catálogo e imágenes pertenecen a la integración del coordinador y a Hermes.

| Santo | Fecha de la celebración | Canonización | Fuente de la fecha |
|---|---|---|---|
| Carlo Acutis | 12 oct | León XIV, 7 sep 2025 | Dicasterio |
| Pier Giorgio Frassati | 4 jul | León XIV, 7 sep 2025 | Dicasterio |
| José Gregorio Hernández | 26 oct | León XIV, 19 oct 2025 | Dicasterio |
| María Carmen Rendiles | 9 may | León XIV, 19 oct 2025 | Dicasterio / CEV |
| María Troncatti | 25 ago | León XIV, 19 oct 2025 | Dicasterio |
| Mama Antula | 7 mar | Francisco, 11 feb 2024 | Dicasterio / Quilmes |
| Cura Brochero | 16 mar | Francisco, 16 oct 2016 | Conferencia Episcopal Argentina |
| Alberto Hurtado | 18 ago | Benedicto XVI, 23 oct 2005 | Iglesia en Chile |
| Teresa de los Andes | 13 jul | Juan Pablo II, 21 mar 1993 | Calendario propio de Chile |
| Laura Montoya | 21 oct | Francisco, 12 may 2013 | Calendario propio de Colombia (memoria obligatoria) |

### Fuentes y decisiones editoriales

Cada ficha contiene URLs de la homilía o decreto de canonización, más fuentes del Dicasterio, episcopados o biografías institucionales. Se consultaron, en particular:

- [Canonizaciones Acutis y Frassati](https://www.vatican.va/content/leo-xiv/en/homilies/2025/documents/20250907-omelia-frassati-acutis.html), [Acutis](https://www.causesanti.va/it/santi-e-beati/carlo-acutis.html), [Frassati](https://www.causesanti.va/it/santi-e-beati/pier-giorgio-frassati.html).
- [Canonizaciones del 19 de octubre de 2025](https://www.vatican.va/content/leo-xiv/en/homilies/2025/documents/20251019-canonizzazioni.html), [Hernández](https://www.causesanti.va/it/santi-e-beati/jose-gregorio-hernandez-cisneros.html), [Rendiles](https://www.causesanti.va/it/santi-e-beati/carmen-rendiles-martinez.html), [Troncatti](https://www.causesanti.va/it/santi-e-beati/maria-troncatti.html). La fecha litúrgica de Hernández es el 26 de octubre, no la fecha de canonización. Se consultó además la revista de la Sociedad Venezolana de Historia de la Medicina para sus estudios y docencia.
- [Mama Antula](https://www.causesanti.va/it/santi-e-beati/maria-antonia-de-san-jose.html), [Brochero: fiesta argentina](https://episcopado.org/ver/2663). Se diferencia expresamente el 16 de marzo, nacimiento de Brochero, del 26 de enero, muerte.
- [Biografía vaticana de Hurtado](https://www.vatican.va/news_services/liturgy/saints/ns_lit_doc_20051023_cruchaga_en.html), [calendario propio de Chile](https://www.iglesia.cl/795-calendario-propio-de-chile.htm), [Teresa de los Andes](https://www.causesanti.va/it/santi-e-beati/teresa-de-jesus-de-los-andes.html). El 13 de julio se toma del calendario chileno, no de su fallecimiento.
- [Decreto de canonización de Laura Montoya](https://www.vatican.va/content/francesco/la/apost_letters/documents/papa-francesco_lettera-ap_20130512_santa-laura-montoya-y-upegui.html), [calendario propio de Colombia](https://mail.cec.org.co/sistema-informativo/mar-adentro-blog/nueva-edicion-del-calendario-liturgico-propio-de-colombia).

Las 30 biografías son redacción original, no reproducción de las fuentes. Se deja `quote: null` y patronazgos vacíos hasta tener documentación específica de las concesiones. No se hacen afirmaciones de milagros, promesas ni rangos litúrgicos no documentados. La fecha de fundación de Laura se limita al año 1914 porque las biografías consultadas difieren en el día de partida hacia Dabeiba. Juan Diego se excluye: ya existe `juan_diego_cuauhtlatoatzin` en el calendario general. Los dos italianos llevan `region: europe` conforme al plan.

### Validación

Se utilizó Python 3.13.5 embebido en una carpeta temporal, sin instalación del sistema; SHA-256 de su ZIP coincide con el SPDX publicado por python.org. Se ejecutó el validador del repositorio sin modificarlo:

```text
WARN  partial delivery: 10 entries
10 entries, 0 errors, 1 warnings
```

Control adicional: 30 biografías, 146–163 palabras cada una; diez claves únicas, cero colisiones de IDs con los cuatro catálogos trimestrales y el lote AAO; fechas válidas. El validador tampoco produjo avisos de parecido de nombres. `git diff --check` limpio. No se ejecutó Gradle ni pruebas de Android: entrega solo de datos, sin modificación de lógica y conforme a la regla 11. Pendiente de revisión editorial y del resto de fichas; **no es el lote completo**.
