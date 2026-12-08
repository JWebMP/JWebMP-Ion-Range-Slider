package com.jwebmp.plugins.ionrangeslider;

import com.jwebmp.core.Page;
import com.jwebmp.core.base.html.DivSimple;
import com.jwebmp.testing.BaseIntegrationTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Serves a rendered page over HTTP using the shared testlib fixture and asserts on the fetched response body.
 */
class IonRangeSliderIntegrationTest extends BaseIntegrationTest {

    @Override
    protected String htmlSupplier() {
        IonRangeSlider<?> slider = new IonRangeSlider<>();
        slider.setID("served");
        slider.setSkin(IonRangeSliderTheme.Modern);
        slider.getOptions().setType(IonRangeSliderTypes.Double).setMin(0).setMax(1000).setFrom(250).setTo(750);

        Page<?> page = new Page<>();
        page.getOptions().setDynamicRender(false);
        page.getBody().add(new DivSimple<>().add(slider));
        // the dynamic script servlet is not part of this module, so inline the script the page serves for its components
        return page.toString(true).replace("</body>", "<script>" + page.renderJavascript() + "</script></body>");
    }

    @Test
    @DisplayName("Served page contains the slider and its serialised options")
    void servedPageCarriesTheSlider() throws Exception {
        runHttpServerSmoke("irs-hidden-input");
    }

    @Override
    protected void validateComponentConsistency(String html) {
        super.validateComponentConsistency(html);
        assertTrue(html.contains("$(\"#served\").ionRangeSlider("), html);
        assertTrue(html.contains("\"skin\" : \"modern\""), html);
        assertTrue(html.contains("\"min\" : 0") && html.contains("\"max\" : 1000"), html);
        assertTrue(html.contains("\"from\" : 250") && html.contains("\"to\" : 750"), html);
    }
}
