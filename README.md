# JWebMP Ion Range Slider

JWebMP wrapper for [ion.rangeSlider](https://github.com/IonDen/ion.rangeSlider) (npm `ion-rangeslider`, MIT).
JPMS module `com.jwebmp.plugins.ionrangeslider`, Java 25.

```xml
<dependency>
    <groupId>com.jwebmp.plugins</groupId>
    <artifactId>ion-range-slider</artifactId>
    <version>2.0.3-SNAPSHOT</version>
</dependency>
```

## Frontend assets

Declared through `IonRangeSliderPageConfigurator` for the Angular build, no bundled copy of the library:

| Annotation | Value |
|---|---|
| `@TsDependency` | `ion-rangeslider` `^2.6.1` |
| `@NgScript` | `node_modules/ion-rangeslider/js/ion.rangeSlider.js` (sortOrder 20, after jQuery) |
| `@NgStyleSheet` | `node_modules/ion-rangeslider/css/ion.rangeSlider.css` |

All skins (flat, big, modern, round, sharp, square) are in that one stylesheet and are selected with the `skin` option.
The library needs jQuery >= 1.8; it was verified against jQuery 4.1.0 with jQuery Migrate 4.0.2, the combination supplied by
the `jquery` plugin.

## Usage

```java
IonRangeSlider<?> slider = new IonRangeSlider<>();
slider.setSkin(IonRangeSliderTheme.Round);
slider.getOptions()
      .setType(IonRangeSliderTypes.Double)
      .setMin(0).setMax(100).setFrom(20).setTo(80)
      .setStep(5).setGrid(true);
```

## Boundaries

The range is validated when the script is rendered (`IonRangeSliderOptions.validate()`):

* `min` greater than `max` throws `IllegalArgumentException`
* `from` / `to` outside `min..max` are clamped into the range, as the library does in the browser
* on a `double` slider `from` greater than `to` throws `IllegalArgumentException`
* `NaN` and infinite bounds throw `IllegalArgumentException`

## Changes from the 2.0.0 wrapper

* `skin` is now an option (`IonRangeSliderTheme`: Flat, Big, Modern, Round, Sharp, Square). The old Html5, Nice and Simple
  skins do not exist in ion.rangeSlider 2.x and were removed.
* `IonRangeSlider<J>`, `IonRangeSliderFeature<J>` and `IonRangeSliderOptions<J>` follow the JWebMP self-type convention: every fluent
  setter (`setSkin`, `setFeature` and all option setters) returns `J`. Extend with `class MySlider extends IonRangeSlider<MySlider>`.
  Code that used the raw `IonRangeSlider` or `IonRangeSliderOptions` types still compiles (with rawtypes warnings).
* `setDisabled` renders the library option `disable`.
* `prefix`, `postfix`, `max_postfix` and `prettify_separator` are `String` (a `char` overload is kept).
* `debounce`, `pin` and `snaps` were Ionic options that the library never had; they are no longer rendered.
  `setDualKnobs(true)` now selects the `double` type.
* Maven coordinates are now `com.jwebmp.plugins:ion-range-slider` (was `com.jwebmp.plugins.ion:jwebmp-ion-range-slider`).

## Licence

Unchanged by this port: the repository still declares GPL-3.0 and a licence decision is pending (DevelopmentSuite #122).
