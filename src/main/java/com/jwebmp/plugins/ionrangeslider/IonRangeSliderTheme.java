package com.jwebmp.plugins.ionrangeslider;

/**
 * The skins that ship with ion.rangeSlider 2.x. All of them are contained in the one
 * {@code ion.rangeSlider.css} stylesheet and are selected with the {@code skin} option, which renders the
 * {@code irs--<skin>} class on the slider.
 * <p>
 * The pre 2.3 skins (html5, nice and simple) no longer exist upstream and have been removed.
 */
public enum IonRangeSliderTheme
{
	Flat,
	Big,
	Modern,
	Round,
	Sharp,
	Square;

	/**
	 * The skin name as understood by the library
	 *
	 * @return the lower case skin name
	 */
	public String getSkinName()
	{
		return name().toLowerCase();
	}

	/**
	 * Returns the skin name
	 */
	@Override
	public String toString()
	{
		return getSkinName();
	}
}
