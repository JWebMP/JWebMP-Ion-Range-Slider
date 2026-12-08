/*
 * Copyright (C) 2017 GedMarc
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */

package com.jwebmp.plugins.ionrangeslider;

import com.jwebmp.core.base.angular.client.annotations.angularconfig.NgScript;
import com.jwebmp.core.base.angular.client.annotations.angularconfig.NgStyleSheet;
import com.jwebmp.core.base.angular.client.annotations.typescript.TsDependency;
import com.jwebmp.core.plugins.PluginInformation;
import com.jwebmp.core.plugins.PluginStatus;
import com.jwebmp.core.services.IPage;
import com.jwebmp.core.services.IPageConfigurator;
import jakarta.validation.constraints.NotNull;

/**
 * Declares ion.rangeSlider (npm {@code ion-rangeslider}) for the Angular build. The library is a jQuery plugin
 * ({@code jquery >= 1.8}, verified against the jQuery 4 build supplied by the jQuery plugin); it expects the global
 * jQuery to be loaded first, which the jQuery plugin guarantees with a lower script sort order.
 * <p>
 * Every skin (flat, big, modern, round, sharp, square) is contained in the one stylesheet and chosen with the
 * {@code skin} option.
 */
@PluginInformation(pluginName = "Ion Range Slider",
		pluginDescription = "Ion.RangeSlider. Is an easy, flexible and responsive range slider with tons of options.",
		pluginUniqueName = "ion-range-slider",
		pluginVersion = "2.6.1",
		pluginDependancyUniqueIDs = "jwebmp-jquery",
		pluginCategories = "selector,numbers,range,sliders, ui,web ui, framework",
		pluginSubtitle = "Ion.RangeSlider. Is an easy, flexible and responsive range slider with tons of options.",
		pluginSourceUrl = "https://github.com/IonDen/ion.rangeSlider",
		pluginWikiUrl = "https://github.com/JWebMP/JWebMP-Ion-Range-Slider/wiki",
		pluginGitUrl = "https://github.com/JWebMP/JWebMP-Ion-Range-Slider",
		pluginIconUrl = "",
		pluginIconImageUrl = "",
		pluginOriginalHomepage = "http://ionden.com/a/plugins/ion.rangeSlider/en.html",
		pluginDownloadUrl = "https://mvnrepository.com/artifact/com.jwebmp.plugins/ion-range-slider",
		pluginGroupId = "com.jwebmp.plugins",
		pluginArtifactId = "ion-range-slider",
		pluginModuleName = "com.jwebmp.plugins.ionrangeslider",
		pluginStatus = PluginStatus.Released,
		pluginLastUpdatedDate = "2026/12/09"
)
@TsDependency(value = "ion-rangeslider", version = "^2.6.1")
@NgScript(value = "node_modules/ion-rangeslider/js/ion.rangeSlider.js", sortOrder = 20)
@NgStyleSheet("node_modules/ion-rangeslider/css/ion.rangeSlider.css")
public class IonRangeSliderPageConfigurator
		implements IPageConfigurator<IonRangeSliderPageConfigurator>
{
	/**
	 * If this configurator is enabled
	 */
	private static boolean enabled = true;

	/*
	 * Constructs a new IonRangeSliderPageConfigurator
	 */
	public IonRangeSliderPageConfigurator()
	{
		//Nothing needed
	}

	/**
	 * Method isEnabled returns the enabled of this IonRangeSliderPageConfigurator object.
	 * <p>
	 * If this configurator is enabled
	 *
	 * @return the enabled (type boolean) of this IonRangeSliderPageConfigurator object.
	 */
	public static boolean isEnabled()
	{
		return IonRangeSliderPageConfigurator.enabled;
	}

	/**
	 * Method setEnabled sets the enabled of this IonRangeSliderPageConfigurator object.
	 * <p>
	 * If this configurator is enabled
	 *
	 * @param mustEnable
	 * 		the enabled of this IonRangeSliderPageConfigurator object.
	 */
	public static void setEnabled(boolean mustEnable)
	{
		IonRangeSliderPageConfigurator.enabled = mustEnable;
	}

	@NotNull
	@Override
	public IPage<?> configure(IPage<?> page)
	{
		return page;
	}

	@Override
	public boolean enabled()
	{
		return IonRangeSliderPageConfigurator.enabled;
	}
}
