package com.jwebmp.plugins.ionrangeslider;

import com.jwebmp.core.Page;
import com.jwebmp.core.base.html.DivSimple;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Renders the component through the real page entry point and asserts on the observable output.
 */
class IonRangeSliderRenderTest {

    private static Page<?> pageWith(IonRangeSlider<?> slider) {
        Page<?> page = new Page<>();
        page.getOptions().setDynamicRender(false);
        page.getBody().add(new DivSimple<>().add(slider));
        return page;
    }

    /** The markup the page renders */
    private static String html(IonRangeSlider<?> slider) {
        return pageWith(slider).toString(true);
    }

    /** The script the page serves for its components (what the dynamic script rendering serves) */
    private static String script(IonRangeSlider<?> slider) {
        return pageWith(slider).renderJavascript().toString();
    }

    @Test
    void rendersHiddenInputAndSerialisedOptions() {
        IonRangeSlider<?> slider = new IonRangeSlider<>();
        slider.setID("irs1");
        slider.setSkin(IonRangeSliderTheme.Round);
        slider.getOptions().setType(IonRangeSliderTypes.Double)
                .setMin(10).setMax(200).setFrom(40).setTo(120).setStep(5)
                .setGrid(true).setPrefix("$").setPostfix("kg").setDisabled(true);

        String html = html(slider);
        assertTrue(html.contains("<input"), html);
        assertTrue(html.contains("id=\"irs1\""), html);
        assertTrue(html.contains("irs-hidden-input"), html);
        assertTrue(html.contains("readonly"), html);

        html = script(slider);
        assertTrue(html.contains("$(\"#irs1\").ionRangeSlider("), html);
        assertTrue(html.contains("\"type\" : \"double\""), html);
        assertTrue(html.contains("\"skin\" : \"round\""), html);
        assertTrue(html.contains("\"min\" : 10"), html);
        assertTrue(html.contains("\"max\" : 200"), html);
        assertTrue(html.contains("\"from\" : 40"), html);
        assertTrue(html.contains("\"to\" : 120"), html);
        assertTrue(html.contains("\"step\" : 5"), html);
        assertTrue(html.contains("\"grid\" : true"), html);
        assertTrue(html.contains("\"prefix\" : \"$\""), html);
        assertTrue(html.contains("\"postfix\" : \"kg\""), html);
        // the library option is "disable", not "disabled"
        assertTrue(html.contains("\"disable\" : true"), html);
        assertFalse(html.contains("\"disabled\""), html);
    }

    @Test
    void snakeCaseLibraryOptionNamesAreUsed() {
        IonRangeSlider<?> slider = new IonRangeSlider<>();
        slider.getOptions().setMin(0).setMax(100).setFromMin(10).setFromMax(60).setToMax(90)
                .setMinInterval(5).setHideMinMax(true).setGridNumber(8).setPrettifyEnabled(false);

        String js = slider.renderJavascript().toString();

        for (String key : new String[] {"from_min", "from_max", "to_max", "min_interval", "hide_min_max", "grid_num",
                "prettify_enabled"}) {
            assertTrue(js.contains("\"" + key + "\""), key + " missing in " + js);
        }
    }

    @Test
    void legacyIonicOnlyOptionsAreNotSerialised() {
        IonRangeSlider<?> slider = new IonRangeSlider<>();
        slider.getOptions().setDebounce(10).setPin(true).setSnaps(true).setDualKnobs(true);

        String js = slider.renderJavascript().toString();

        assertFalse(js.contains("debounce") || js.contains("\"pin\"") || js.contains("snaps") || js.contains("dualKnobs"), js);
        // dual knobs maps onto the double type
        assertTrue(js.contains("\"type\" : \"double\""), js);
    }

    @Test
    void everySkinRendersItsOwnName() {
        for (IonRangeSliderTheme skin : IonRangeSliderTheme.values()) {
            IonRangeSlider<?> slider = new IonRangeSlider<>().setSkin(skin);
            assertTrue(slider.renderJavascript().toString().contains("\"skin\" : \"" + skin.name().toLowerCase() + "\""));
            assertEquals(skin, slider.getSkin());
        }
        assertEquals(6, IonRangeSliderTheme.values().length);
    }

    @Test
    void minGreaterThanMaxIsRejected() {
        IonRangeSlider<?> slider = new IonRangeSlider<>();
        slider.getOptions().setMin(100).setMax(10);

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> slider.getOptions().validate());
        assertTrue(ex.getMessage().contains("min (100)") && ex.getMessage().contains("max (10)"), ex.getMessage());
        // and the page render refuses it as well
        assertTrue(rootCause(assertThrows(RuntimeException.class, () -> script(slider))) instanceof IllegalArgumentException);
    }

    @Test
    void fromAboveMaxAndToBelowMinAreClampedIntoRange() {
        IonRangeSlider<?> slider = new IonRangeSlider<>();
        slider.getOptions().setType(IonRangeSliderTypes.Double).setMin(10).setMax(100).setFrom(-5).setTo(500);

        String html = script(slider);

        assertTrue(html.contains("\"from\" : 10"), html);
        assertTrue(html.contains("\"to\" : 100"), html);
        assertFalse(html.contains("500") || html.contains("-5"), html);
    }

    @Test
    void singleSliderFromAboveMaxIsClampedToMax() {
        IonRangeSlider<?> slider = new IonRangeSlider<>();
        slider.getOptions().setMin(0).setMax(50).setFrom(51);

        assertTrue(slider.renderJavascript().toString().contains("\"from\" : 50"));
    }

    @Test
    void valuesOnTheBoundariesAreKept() {
        IonRangeSlider<?> slider = new IonRangeSlider<>();
        slider.getOptions().setType(IonRangeSliderTypes.Double).setMin(0).setMax(100).setFrom(0).setTo(100);

        String js = slider.renderJavascript().toString();
        assertTrue(js.contains("\"from\" : 0") && js.contains("\"to\" : 100"), js);
    }

    @Test
    void minEqualToMaxIsAccepted() {
        IonRangeSlider<?> slider = new IonRangeSlider<>();
        slider.getOptions().setMin(7).setMax(7).setFrom(7);

        String js = slider.renderJavascript().toString();
        assertTrue(js.contains("\"min\" : 7") && js.contains("\"max\" : 7"), js);
    }

    @Test
    void doubleSliderWithFromAboveToIsRejected() {
        IonRangeSlider<?> slider = new IonRangeSlider<>();
        slider.getOptions().setType(IonRangeSliderTypes.Double).setMin(0).setMax(100).setFrom(80).setTo(20);

        assertThrows(IllegalArgumentException.class, () -> slider.getOptions().validate());
    }

    @Test
    void nonFiniteBoundsAreRejected() {
        IonRangeSlider<?> slider = new IonRangeSlider<>();
        slider.getOptions().setMax(Double.NaN);
        assertThrows(IllegalArgumentException.class, () -> slider.getOptions().validate());

        IonRangeSlider<?> infinite = new IonRangeSlider<>();
        infinite.getOptions().setMin(Double.NEGATIVE_INFINITY);
        assertThrows(IllegalArgumentException.class, () -> infinite.getOptions().validate());
    }

    @Test
    void decimalStepsAreSerialisedAsNumbers() {
        IonRangeSlider<?> slider = new IonRangeSlider<>();
        slider.getOptions().setMin(-0.5).setMax(0.5).setStep(0.25).setFrom(0.25);

        String js = slider.renderJavascript().toString();
        assertTrue(js.contains("\"min\" : -0.5") && js.contains("\"step\" : 0.25") && js.contains("\"from\" : 0.25"), js);
    }

    static class MySlider extends IonRangeSlider<MySlider> {}

    static class MyOptions extends IonRangeSliderOptions<MyOptions> {}

    @Test
    void fluentSettersReturnTheGenericSelfTypeWithoutCasts() {
        MySlider slider = new MySlider().setSkin(IonRangeSliderTheme.Big).setFeature(new IonRangeSliderFeature<>(new MySlider()));
        assertNotNull(slider);

        MyOptions options = new MyOptions().setMin(1).setMax(9).setFrom(3).setType(IonRangeSliderTypes.Single)
                .setPrefix('$').setPostfix("kg").setDisabled(false).setSkin(IonRangeSliderTheme.Sharp);
        assertEquals(3, options.getFrom());
        assertSame(options, options.validate());
    }

    private static Throwable rootCause(Throwable t) {
        while (t.getCause() != null && t.getCause() != t) {
            t = t.getCause();
        }
        return t;
    }
}
