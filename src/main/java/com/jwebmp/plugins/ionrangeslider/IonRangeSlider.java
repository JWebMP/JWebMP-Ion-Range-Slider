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

import com.jwebmp.core.base.html.Input;
import com.jwebmp.core.base.html.attributes.InputAttributes;
import com.jwebmp.core.plugins.ComponentInformation;

/**
 * A range slider backed by ion.rangeSlider, rendered on a hidden text input. Requires jQuery.
 *
 * @author GedMarc
 * @since 09 Jun 2017
 */
@ComponentInformation(name = "Ion Range Slider",
		description = "Ion.RangeSlider. Is an easy, flexible and responsive range slider with tons of options.",
		url = "https://github.com/JWebMP/JWebMP-Ion-Range-Slider")
public class IonRangeSlider<J extends IonRangeSlider<J>>
		extends Input<InputAttributes, J>
{


	/**
	 * The feature for this select
	 */
	private IonRangeSliderFeature<?> feature;

	/*
	 * Constructs a new IonRangeSlider
	 */
	public IonRangeSlider()
	{
		addFeature(getFeature());
		addClass("irs-hidden-input");
		addAttribute("readonly", "");
	}

	/**
	 * Returns the feature for this component
	 *
	 * @return
	 */
	public IonRangeSliderFeature<?> getFeature()
	{
		if (feature == null)
		{
			feature = new IonRangeSliderFeature<>(this);
		}
		return feature;
	}

	/**
	 * Sets the feature for this bootstrap drop down
	 *
	 * @param feature
	 *
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public J setFeature(IonRangeSliderFeature<?> feature)
	{
		this.feature = feature;
		return (J) this;
	}

	@Override
	public IonRangeSliderOptions<?> getOptions()
	{
		return getFeature().getOptions();
	}

	@Override
	public int hashCode()
	{
		return super.hashCode();
	}

	@Override
	public boolean equals(Object o)
	{
		return super.equals(o);
	}

	/**
	 * Gets the skin
	 *
	 * @return the skin, or null when the library default (flat) applies
	 */
	public IonRangeSliderTheme getSkin()
	{
		return getFeature().getOptions().getSkin();
	}

	/**
	 * Sets the skin. All skins are in the one stylesheet, so this only selects the {@code irs--<skin>} class through the
	 * {@code skin} option.
	 *
	 * @param skin
	 * 		The skin to apply
	 *
	 * @return this
	 */
	@SuppressWarnings("unchecked")
	public J setSkin(IonRangeSliderTheme skin)
	{
		getFeature().getOptions().setSkin(skin);
		return (J) this;
	}
}
