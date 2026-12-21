<div align="center">

# atak-gl

**ATAK en galego: un plugin que traduce a interface de ATAK-CIV.<br>
Descricións, configuración, avisos e diálogos en galego. Bloodhound, Geofence e compañía seguen chamándose igual.**

Galego · [🇬🇧 English](README.en.md)

![Licenza: GPL-3.0](https://img.shields.io/badge/licenza-GPL--3.0--or--later-blue?style=for-the-badge)
![Estado: pendente de probar en ATAK](https://img.shields.io/badge/estado-pendente_de_probar-orange?style=for-the-badge)

![ATAK-CIV 4.6](https://img.shields.io/badge/ATAK--CIV-4.6-6b7d2b?style=flat-square)
![Textos traducidos](https://img.shields.io/badge/textos-3878-555?style=flat-square)
![Sen Gradle](https://img.shields.io/badge/compila-sen_Gradle-555?style=flat-square)

[Capturas](docs/CAPTURAS.md) · [Glosario](GLOSARIO.md) · [Como funciona](#como-funciona) · [Compilar](#compilar) · [Limitacións](#limitacións)

<img src="docs/img/capturas/ajustes-bloodhound.png" width="100%" alt="Configuración de Bloodhound en ATAK-CIV traducida ao galego por atak-gl">

<img src="docs/img/capturas/menu-herramientas.jpg" width="100%" alt="Menú de ferramentas de ATAK-CIV en galego">

</div>

## A idea

ATAK-CIV non trae galego: cun Android en galego vese en inglés. **atak-gl** engade unha tradución feita á man:

- **3878 textos e 39 listas de opcións** traducidos: configuración, descricións, avisos, diálogos e menús.
- **Os nomes de ferramentas non se traducen**: Bloodhound, Geofence, GeoChat, Data Package, Point Dropper,
  Range & Bearing, Red X, Quick Pic, Lasso, 9-Line, CASEVAC… Os xenéricos si: *Contacts → Contactos*,
  *Routes → Rutas*, *Settings → Configuración*. Os criterios están no [glosario](GLOSARIO.md).
- **Funciona con Android en galego, en inglés ou en castelán.** O plugin recoñece tanto o texto orixinal como a
  tradución automática que trae ATAK e pon a súa nos dous casos.
- **Non modifica ATAK.** É un plugin normal; cárgase ou descárgase desde *Configuración → Plugins*.

É o irmán galego de [atak-es](https://github.com/antonigaudi/atak-es) e usa o mesmo código. **Non instales os
dous á vez**: cada un tentaría poñer o seu idioma.

## Como funciona

Un plugin de ATAK non pode substituír os recursos da aplicación, así que o plugin traduce o que se ve na pantalla:

1. Ao cargarse, le `assets/gl.json` (a tradución por nome de recurso) e pregúntalle a ATAK que texto ten cada
   recurso en inglés e no idioma do dispositivo. Con iso fai un dicionario *texto visible → galego*.
2. Os textos con ocos (`Delete %s?`, `Downloading %1$s from %2$s`) convértense en patróns, de modo que tamén se
   traducen as mensaxes con nomes de ficheiro, indicativos ou números dentro.
3. Percorre todas as xanelas de ATAK (a principal, a configuración, os diálogos e os menús emerxentes) e cambia
   cada texto que teña tradución **xusto antes de debuxarse**. O que escribe o usuario non se toca.

O código está en [`plugin/src/main/java/gal/atakgl/plugin/`](plugin/src/main/java/gal/atakgl/plugin/).

## Instalar

Cómpre unha versión de ATAK que acepte plugins de terceiros:

- **ATAK-CIV de desenvolvemento** (o `atak.apk` que vén co SDK de ATAK-CIV 4.6): acepta o plugin tal cal.
- **ATAK-CIV de Google Play**: só carga plugins asinados polo TAK Product Center, así que habería que pasar o
  plugin polo seu proceso de sinatura ([tak.gov](https://tak.gov/)).

1. Instala `build/atak-gl.apk` no móbil (abríndoo desde o xestor de ficheiros ou con `adb install build/atak-gl.apk`).
2. Abre ATAK e toca **☰** → **Plugins**. Se a lista está baleira, preme o botón de actualizar e despois **OK**.
3. Marca a caixa de **ATAK en galego** e preme **Load**.

## Compilar

Compílase sen Gradle, coas ferramentas do Android SDK. Cómpre:

- Android SDK con `build-tools` e unha plataforma (`ANDROID_HOME`, por defecto `~/Android/Sdk`).
- Un JDK 11 ou superior (`JAVA_HOME`).
- `main.jar` do SDK de ATAK-CIV 4.6, copiado en `sdk/main.jar` (ou indicado con `ATAK_MAIN_JAR`).

```bash
./compilar.sh              # xera build/atak-gl.apk
herramientas/probar.sh     # valida a tradución e proba o dicionario
```

## Mellorar a tradución

Todo está en [`traduccion/gl.json`](traduccion/gl.json). Cada texto ten o orixinal (`en`), a tradución revisada
ao castelán de atak-es (`es`, só como referencia) e a galega (`gl`). Cambia o `gl`, executa
`herramientas/probar.sh` e volve compilar. As comprobacións fallan se unha tradución non ten os mesmos ocos
(`%s`, `%1$d`…) que o orixinal ou se un mesmo texto inglés se traduce de dúas maneiras.

## Limitacións

- **Aínda non se probou en ATAK.** O código é o de atak-es, que si se probou, pero a tradución galega pode ter
  textos que non caben ou que en contexto se len mal.
- **Os avisos emerxentes (toasts)** debúxaos Android desde a versión 11, fóra de ATAK, e non se traducen.
- **O que se debuxa dentro do mapa** non se traduce.
- Só para **ATAK-CIV 4.6.0.5**. Con outras versións, os textos novos quedan en inglés.

## Créditos e licenza

[ATAK-CIV](https://tak.gov/), do TAK Product Center, publicado baixo GPL-3.0. Este proxecto non está afiliado
nin avalado por el. Licenza: [GPL-3.0-or-later](LICENSE).
