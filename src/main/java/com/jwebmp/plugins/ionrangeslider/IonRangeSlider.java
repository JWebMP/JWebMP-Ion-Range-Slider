/*
 * Copyright (C) 2017 GedMarc
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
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
