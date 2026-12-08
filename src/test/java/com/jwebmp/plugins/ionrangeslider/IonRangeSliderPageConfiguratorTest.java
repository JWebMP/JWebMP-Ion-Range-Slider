package com.jwebmp.plugins.ionrangeslider;

import com.jwebmp.core.base.angular.client.annotations.angularconfig.NgScript;
import com.jwebmp.core.base.angular.client.annotations.angularconfig.NgStyleSheet;
import com.jwebmp.core.base.angular.client.annotations.typescript.TsDependency;
import com.jwebmp.core.services.IPageConfigurator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class IonRangeSliderPageConfiguratorTest {

    @Test
    void declaresTheNpmPackageAtItsCurrentStableVersion() {
        TsDependency dependency = IonRangeSliderPageConfigurator.class.getAnnotation(TsDependency.class);
        assertNotNull(dependency);
        assertEquals("ion-rangeslider", dependency.value());
        assertEquals("^2.6.1", dependency.version());
    }

    @Test
    void scriptAndStylesheetUseThePathsThatShipInTheNpmPackage() {
        NgScript script = IonRangeSliderPageConfigurator.class.getAnnotation(NgScript.class);
        assertEquals("node_modules/ion-rangeslider/js/ion.rangeSlider.js", script.value());
        // jQuery (sortOrder 1) must be loaded before the plugin
        assertTrue(script.sortOrder() > 2, "ion.rangeSlider must load after jQuery and jQuery Migrate");

        NgStyleSheet css = IonRangeSliderPageConfigurator.class.getAnnotation(NgStyleSheet.class);
        assertEquals("node_modules/ion-rangeslider/css/ion.rangeSlider.css", css.value());
        // the old per skin files (ion.rangeSlider.skinFlat.css and friends) do not exist in 2.x
        assertFalse(css.value().contains("skin"));
    }

    @Test
    void isDiscoveredThroughTheServiceLoader() {
        var descriptor = IonRangeSliderPageConfigurator.class.getModule().getDescriptor();
        assertNotNull(descriptor, "the plugin must run as a named JPMS module");
        boolean provided = descriptor.provides().stream()
                .filter(p -> p.service().equals(IPageConfigurator.class.getName()))
                .anyMatch(p -> p.providers().contains(IonRangeSliderPageConfigurator.class.getName()));
        assertTrue(provided, "module-info must provide IonRangeSliderPageConfigurator as an IPageConfigurator");
        // and the META-INF/services entry used on the classpath names the same class
        try (var in = IonRangeSliderPageConfigurator.class.getResourceAsStream(
                "/META-INF/services/" + IPageConfigurator.class.getName())) {
            assertNotNull(in);
            assertEquals(IonRangeSliderPageConfigurator.class.getName(), new String(in.readAllBytes()).trim());
        } catch (java.io.IOException e) {
            throw new java.io.UncheckedIOException(e);
        }
    }

    @Test
    void canBeSwitchedOff() {
        try {
            IonRangeSliderPageConfigurator.setEnabled(false);
            assertFalse(new IonRangeSliderPageConfigurator().enabled());
        } finally {
            IonRangeSliderPageConfigurator.setEnabled(true);
        }
        assertTrue(IonRangeSliderPageConfigurator.isEnabled());
    }
}
