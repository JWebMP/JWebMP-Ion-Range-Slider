module com.jwebmp.plugins.ionrangeslider {
    exports com.jwebmp.plugins.ionrangeslider;

    requires transitive com.jwebmp.core;
    requires transitive com.jwebmp.plugins.jquery;
    requires com.jwebmp.client;
    requires com.jwebmp.core.base.angular.client;
    requires com.guicedee.client;
    requires com.guicedee.jsonrepresentation;
    requires tools.jackson.databind;
    requires com.fasterxml.jackson.annotation;

    provides com.jwebmp.core.services.IPageConfigurator with
            com.jwebmp.plugins.ionrangeslider.IonRangeSliderPageConfigurator;
    provides com.guicedee.client.services.config.IGuiceScanModuleExclusions with
            com.jwebmp.plugins.ionrangeslider.implementations.IonRangeSliderExclusionsModule;
    provides com.guicedee.client.services.config.IGuiceScanJarExclusions with
            com.jwebmp.plugins.ionrangeslider.implementations.IonRangeSliderExclusionsModule;

    opens com.jwebmp.plugins.ionrangeslider to
            tools.jackson.databind,
            com.jwebmp.core,
            com.google.guice;
    opens com.jwebmp.plugins.ionrangeslider.implementations to
            com.google.guice;
}
