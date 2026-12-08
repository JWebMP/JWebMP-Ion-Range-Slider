package com.jwebmp.plugins.ionrangeslider.implementations;

import com.guicedee.client.services.config.IGuiceScanJarExclusions;
import com.guicedee.client.services.config.IGuiceScanModuleExclusions;
import java.util.LinkedHashSet;
import java.util.Set;

/** SPI services and direct resource access do not require scanning this library. */
public class IonRangeSliderExclusionsModule
        implements IGuiceScanModuleExclusions<IonRangeSliderExclusionsModule>,
                IGuiceScanJarExclusions<IonRangeSliderExclusionsModule> {
    @Override
    public Set<String> excludeModules() {
        return Set.of("com.jwebmp.plugins.ionrangeslider");
    }

    @Override
    public Set<String> excludeJars() {
        Set<String> jars = new LinkedHashSet<>();
        jars.add("ion-range-slider.jar");
        for (int digit = 0; digit <= 9; digit++) jars.add("ion-range-slider-" + digit + "*.jar");
        return jars;
    }
}
