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
| Mama Antula | 7 mar | Francisco, 11 feb 2024 | Dicasterio |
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
- [Decreto de canonización de Laura Montoya](https://www.vatican.va/content/francesco/la/apost_letters/documents/papa-francesco_lettera-ap_20130512_santa-laura-montoya-y-upegui.html), [calendario propio de Colombia](https://www.cec.org.co/sistema-informativo/mar-adentro-blog/nueva-edicion-del-calendario-liturgico-propio-de-colombia).

Las 30 biografías son redacción original, no reproducción de las fuentes. Se deja `quote: null` y patronazgos vacíos hasta tener documentación específica de las concesiones. No se hacen afirmaciones de milagros, promesas ni rangos litúrgicos no documentados. La fecha de fundación de Laura se limita al año 1914 porque las biografías consultadas difieren en el día de partida hacia Dabeiba. Juan Diego se excluye: ya existe `juan_diego_cuauhtlatoatzin` en el calendario general. Los dos italianos llevan `region: europe` conforme al plan.

### Validación

Se utilizó Python 3.13.5 embebido en una carpeta temporal, sin instalación del sistema; SHA-256 de su ZIP coincide con el SPDX publicado por python.org. Se ejecutó el validador del repositorio sin modificarlo:

```text
WARN  partial delivery: 10 entries
10 entries, 0 errors, 1 warnings
```

Control adicional: 30 biografías, 146–163 palabras cada una; diez claves únicas, cero colisiones de IDs con los cuatro catálogos trimestrales y el lote AAO; fechas válidas. El validador tampoco produjo avisos de parecido de nombres. `git diff --check` limpio. No se ejecutó Gradle ni pruebas de Android: entrega solo de datos, sin modificación de lógica y conforme a la regla 11. Pendiente de revisión editorial y del resto de fichas; **no es el lote completo**.

## Entrega parcial 2 · 22 fichas (6-dic-2026)

Buzón oficial consultado en `46371d9c`. Se incorporan los remates de la crítica de contenido 3: observancias locales y no universales para Hernández, Troncatti, Rendiles, Mama Antula y Hurtado; enlace CEC de Colombia corregido; homilía de Mama Antula en www.vatican.va (italiano), retirada de la referencia de Quilmes; calendario propio chileno añadido a Hurtado; ingreso de Hernández en la Cartuja de Farneta en 1908, retorno por salud tras nueve meses, y paridad de la conclusión en ES/EN/PT.

Nuevas fichas (todas las URL institucionales constan en el JSON):

| Santo | Fecha usada | Canonización | Fuente de la fecha |
|---|---|---|---|
| Mariana de Jesús Paredes | 26 may | Pío XII, 9 jul 1950 | Dicasterio |
| Narcisa de Jesús Martillo | 8 dic | Benedicto XVI, 12 oct 2008 | Dicasterio |
| Miguel Febres Cordero | 9 feb | Juan Pablo II, 21 oct 1984 | La Salle |
| Juan Macías | 18 sep | Pablo VI, 28 sep 1975 | Conferencia Episcopal Peruana |
| Francisco Solano | 14 jul | Benedicto XIII, 27 dic 1726 | Dicasterio / provincia franciscana |
| Pedro de San José Betancur | 24 abr | Juan Pablo II, 30 jul 2002 | Diócesis de Sololá-Chimaltenango |
| Óscar Romero | 24 mar | Francisco, 14 oct 2018 | Dicasterio |
| Dulce dos Pobres | 13 ago | Francisco, 13 oct 2019 | CNBB |
| Frei Galvão | 25 oct | Benedicto XVI, 11 may 2007 | CNBB |
| Madre Paulina | 9 jul | Juan Pablo II, 19 may 2002 | CNBB |
| José de Anchieta | 9 jun | Francisco, 3 abr 2014 (equipolente) | CNBB |
| Mártires de Cunhaú y Uruaçu | 3 oct | Francisco, 15 oct 2017 | CNBB |

Decisiones de fuentes: el calendario de la [CNBB](https://www.cnbb.org.br/missal-romano-calendario-proprio-dos-santos-brasil/) confirma las cinco fechas brasileñas, sin especificar sus rangos; no se inventan. Galvão: 25 oct en Brasil frente a 23 dic en el Dicasterio. Macías: 18 sep en Perú frente a 16 sep en el Dicasterio; se corrige asimismo su fecha de muerte al 16 sep, conforme al Dicasterio y a los dominicos. Betancur: 24 abr en la diócesis guatemalteca citada frente a 25 abr en el Dicasterio. Narcisa: se usa la fecha del Dicasterio, sin atribuirle rango universal. Para Solano no se localizó la bula de 1726 en vatican.va: se conservan las fichas oficiales del Dicasterio y de la provincia franciscana; la URL franciscana con 1905 es un calendario navegable y sí muestra el 14 de julio y el santo correcto. Se comprobó la accesibilidad y pertinencia de las fuentes nuevas, incluidos los documentos antiguos de Mariana de Paredes y Febres Cordero y las cinco fichas brasileñas del Dicasterio. No se atribuyen patronazgos ni citas sin documentación.

Validación oficial sin modificar el validador: 22 entradas, 0 errores, 5 avisos (entrega parcial, dominio causesanti.va de Solano, tres falsos positivos por el nombre religioso de Madre Paulina, que no es Teresa de Ávila, Teresa de Lisieux ni la celebración del Nombre de Jesús). Comprobación independiente: 66 biografías, 130–169 palabras, fechas válidas, claves únicas sin colisiones con catálogos trimestrales ni AAO. Sin Gradle ni pruebas Android por tratarse solo de datos.

Pendientes: nueve fichas de México, Paraguay/Río de la Plata, Norteamérica y Hawái. No es entrega final. La integración y las imágenes siguen reservadas al coordinador y Hermes.
