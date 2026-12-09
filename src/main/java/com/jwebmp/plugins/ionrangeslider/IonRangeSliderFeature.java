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

import com.jwebmp.core.Feature;
import com.jwebmp.core.base.ComponentHierarchyBase;

import static com.guicedee.modules.services.jsonrepresentation.json.StaticStrings.STRING_CLOSING_BRACKET_SEMICOLON;

/**
 * Creates toast messages
 *
 * @author GedMarc
 * @since 09 Jun 2017
 */
public class IonRangeSliderFeature<J extends IonRangeSliderFeature<J>>
		extends Feature<J, IonRangeSliderOptions<?>, J>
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
