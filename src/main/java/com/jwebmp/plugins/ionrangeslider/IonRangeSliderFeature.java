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

import com.jwebmp.core.Feature;
import com.jwebmp.core.base.ComponentHierarchyBase;

import static com.guicedee.modules.services.jsonrepresentation.json.StaticStrings.STRING_CLOSING_BRACKET_SEMICOLON;

/**
 * Creates toast messages
 *
 * @author GedMarc
 * @since 09 Jun 2017
 */
public class IonRangeSliderFeature
		extends Feature<IonRangeSliderFeature, IonRangeSliderOptions<?>, IonRangeSliderFeature>
{
	/*
	 * Constructs a new IonRangeSliderFeature
	 */
	public IonRangeSliderFeature(ComponentHierarchyBase component)
	{
		super("IonRangeSliderFeature", component);
	}
	
	/**
	 * Adding a feature to a component renders it once, before the caller has had the chance to set any options. The script is
	 * therefore rebuilt from the current options every time it is rendered, which is also where the min/max boundaries are
	 * validated.
	 */
	@Override
	public StringBuilder renderJavascript()
	{
		getQueries().clear();
		setRenderAfterLoad(false);
		return super.renderJavascript();
	}

	@Override
	protected void assignFunctionsToComponent()
	{
		getOptions().validate();
		addQuery(getComponent().asBase()
		                       .getJQueryID() + "ionRangeSlider(" + getOptions() + STRING_CLOSING_BRACKET_SEMICOLON);
	}
	
	/**
	 * Returns the options
	 *
	 * @return
	 */
	@Override
	public IonRangeSliderOptions<?> getOptions()
	{
		if (super.getOptions() == null)
		{
			setOptions(new IonRangeSliderOptions<>());
		}
		return super.getOptions();
	}
	
}
