package com.jwebmp.plugins.ionrangeslider;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.jwebmp.core.htmlbuilder.javascript.JavaScriptPart;
import com.jwebmp.core.htmlbuilder.javascript.JavascriptFunction;

import java.util.ArrayList;
import java.util.List;

/**
 * All the options available for Bootstrap Switch
 *
 * @author GedMarc
 * @since 09 Jun 2017
 */
public class IonRangeSliderOptions<J extends IonRangeSliderOptions<J>>
		extends JavaScriptPart<J>
{
	/**
	 * How long, in milliseconds, to wait to trigger the ionChange event after each change in the range value. Default 0.
	 */
	@JsonIgnore
	private Integer debounce;
	/**
	 * Show two knobs. Defaults to false.
	 */
	@JsonIgnore
	private Boolean dualKnobs;
	/**
	 * Maximum integer value of the range. Defaults to 100.
	 */
	private Number max;
	/**
	 * Minimum integer value of the range. Defaults to 0.
	 */
	private Number min;
	/**
	 * If true, a pin with integer value is shown when the knob is pressed. Defaults to false.
	 */
	@JsonIgnore
	private Boolean pin;
	/**
	 * If true, the knob snaps to tick marks evenly spaced based on the step property value. Defaults to false.
	 */
	@JsonIgnore
	private Boolean snaps;
	/**
	 * Specifies the value granularity. Defaults to 1.
	 */
	private Number step;
	/**
	 * The ion Range Slider Types
	 */
	private IonRangeSliderTypes type;
	/**
	 * The number on the slider to place the range first item
	 */
	private Number from;
	/**
	 * The number on the slider to place the second ranger slider
	 */
	private Number to;
	/**
	 * Whether or not to show a grid
	 */
	private Boolean grid;
	/**
	 * Any prefix for the number entered
	 */
	private String prefix;
	/**
	 * Use a custom range of numbers for the slider
	 */
	private List<Number> values;
	/**
	 * Whether numbers should be beautified
	 */
	@JsonProperty("prettify_enabled")
	private Boolean prettifyEnabled;
	/**
	 * Sets a specific thousand separater
	 */
	@JsonProperty("prettify_separator")
	private String prettifySeparater;
	/**
	 * A custom function used to prettify the numbers
	 */
	private JavascriptFunction prettify;
	/**
	 * A given postfix for a number
	 */
	private String postfix;

	/**
	 * A given postfix for the displayed maximum number
	 */
	@JsonProperty("max_postfix")
	private String maxPostfix;
	/**
	 * Show the decoration for both min and max in the value field
	 */
	@JsonProperty("decorate_both")
	private Boolean decorateBoth;
	/**
	 * Use your own separator symbol with values_separator option. Like →
	 */
	@JsonProperty("values_separator")
	/**
	 * Specifies any values separator as needed
	 */
	private String valueSeparator;
	@JsonProperty("hide_min_max")
	/**
	 * Hides the mix max field
	 */
	private Boolean hideMinMax;
	/**
	 * Hides the from and the to
	 */
	@JsonProperty("hide_from_to")
	private Boolean hideFromTo;
	/**
	 * slider labels are far away outside it's container by default, can fix it with ease if you wish, with force_edges attribute:
	 */
	@JsonProperty("force_edges")
	private Boolean forceEdges;
	/**
	 * Specify number of steps in grid number
	 */
	@JsonProperty("grid_num")
	private Number gridNumber;
	/**
	 * Have pre-defined step? You can snap grid to it:
	 */
	@JsonProperty("grid_snap")
	private Boolean gridSnap;
	/**
	 * Fixes the from handler
	 */
	@JsonProperty("from_fixed")
	private Boolean fromFixed;
	/**
	 * fixes the to handle
	 */
	@JsonProperty("to_fixed")
	private Boolean toFixed;
	/**
	 * sets the minimum from
	 */
	@JsonProperty("from_min")
	private Number fromMin;
	/**
	 * Sets the maximum from
	 */
	@JsonProperty("from_max")
	private Number fromMax;
	/**
	 * Sets the minimum to
	 */
	@JsonProperty("to_min")
	private Number toMin;
	/**
	 * Sets the maxmium to
	 */
	@JsonProperty("to_max")
	private Number toMax;
	/**
	 * If the slider is disabled
	 */
	@JsonProperty("disable")
	private Boolean disabled;
	/**
	 * If keyboard can be used
	 */
	private Boolean keyboard;
	/**
	 * The step to apply when using the keyboard
	 */
	@JsonProperty("keyboard_step")
	private Number keyboardStep;
	/**
	 * The minimum interval to apply
	 */
	@JsonProperty("min_interval")
	private Number minInterval;
	/**
	 * The maximum interval to apply
	 */
	@JsonProperty("max_interval")
	private Number maxInterval;
	/**
	 * The drag interval to apply
	 */
	@JsonProperty("drag_interval")
	private Boolean dragInterval;

	/**
	 * The skin to apply, one of flat, big, modern, round, sharp or square. All skins ship in the one stylesheet.
	 */
	private IonRangeSliderTheme skin;
	/**
	 * Locks the slider so it cannot be moved by the user
	 */
	private Boolean block;
	/**
	 * Extra css classes added to the slider container
	 */
	@JsonProperty("extra_classes")
	private String extraClasses;
	/**
	 * Centres the grid labels on their ticks
	 */
	@JsonProperty("grid_margin")
	private Boolean gridMargin;
	/**
	 * Prefix of the minimum label
	 */
	@JsonProperty("min_prefix")
	private String minPrefix;
	/**
	 * Prefix of the maximum label
	 */
	@JsonProperty("max_prefix")
	private String maxPrefix;
	/**
	 * Allows the handles to be dragged past the from and to limits
	 */
	@JsonProperty("drag_over_limit")
	private Boolean dragOverLimit;
	/**
	 * Shows a shadow for the from limit
	 */
	@JsonProperty("from_shadow")
	private Boolean fromShadow;
	/**
	 * Shows a shadow for the to limit
	 */
	@JsonProperty("to_shadow")
	private Boolean toShadow;

	/**
	 * Constructs a new instance of the image range slider
	 */
	public IonRangeSliderOptions()
	{
		//Nothing needed
	}

	/**
	 * How long, in milliseconds, to wait to trigger the ionChange event after each change in the range value. Default 0.
	 *
	 * @return
	 */
	@JsonIgnore
	public Integer getDebounce()
	{
		return debounce;
	}

	/**
	 * How long, in milliseconds, to wait to trigger the ionChange event after each change in the range value. Default 0.
	 *
	 * @param debounce
	 *
	 * @return
	 */
	public IonRangeSliderOptions setDebounce(Integer debounce)
	{
		this.debounce = debounce;
		return this;
	}

	/**
	 * Show two knobs. Defaults to false.
	 *
	 * @return
	 */
	@JsonIgnore
	public Boolean getDualKnobs()
	{
		return dualKnobs;
	}

	/**
	 * Show two knobs. Defaults to false.
	 *
	 * @param dualKnobs
	 *
	 * @return
	 */
	public IonRangeSliderOptions setDualKnobs(Boolean dualKnobs)
	{
		this.dualKnobs = dualKnobs;
		this.type = Boolean.TRUE.equals(dualKnobs) ? IonRangeSliderTypes.Double : IonRangeSliderTypes.Single;
		return this;
	}

	/**
	 * Maximum integer value of the range. Defaults to 100.
	 *
	 * @return
	 */
	public Number getMax()
	{
		return max;
	}

	/**
	 * Maximum integer value of the range. Defaults to 100.
	 *
	 * @param max
	 *
	 * @return
	 */
	public IonRangeSliderOptions setMax(Number max)
	{
		this.max = max;
		return this;
	}

	/**
	 * Minimum integer value of the range. Defaults to 0.
	 *
	 * @return
	 */
	public Number getMin()
	{
		return min;
	}

	/**
	 * Minimum integer value of the range. Defaults to 0.
	 *
	 * @param min
	 *
	 * @return
	 */
	public IonRangeSliderOptions setMin(Number min)
	{
		this.min = min;
		return this;
	}

	/**
	 * If true, a pin with integer value is shown when the knob is pressed. Defaults to false.
	 *
	 * @return
	 */
	@JsonIgnore
	public Boolean getPin()
	{
		return pin;
	}

	/**
	 * If true, a pin with integer value is shown when the knob is pressed. Defaults to false.
	 *
	 * @param pin
	 *
	 * @return
	 */
	public IonRangeSliderOptions setPin(Boolean pin)
	{
		this.pin = pin;
		return this;
	}

	/**
	 * If true, the knob snaps to tick marks evenly spaced based on the step property value. Defaults to false.
	 *
	 * @return
	 */
	@JsonIgnore
	public Boolean getSnaps()
	{
		return snaps;
	}

	/**
	 * If true, the knob snaps to tick marks evenly spaced based on the step property value. Defaults to false.
	 *
	 * @param snaps
	 *
	 * @return
	 */
	public IonRangeSliderOptions setSnaps(Boolean snaps)
	{
		this.snaps = snaps;
		return this;
	}

	/**
	 * Specifies the value granularity. Defaults to 1.
	 *
	 * @return
	 */
	public Number getStep()
	{
		return step;
	}

	/**
	 * Specifies the value granularity. Defaults to 1.
	 *
	 * @param step
	 *
	 * @return
	 */
	public IonRangeSliderOptions setStep(Number step)
	{
		this.step = step;
		return this;
	}

	/**
	 * The ion Range Slider Types
	 *
	 * @return
	 */
	public IonRangeSliderTypes getType()
	{
		return type;
	}

	/**
	 * The ion Range Slider Types
	 *
	 * @param type
	 *
	 * @return
	 */
	public IonRangeSliderOptions setType(IonRangeSliderTypes type)
	{
		this.type = type;
		return this;
	}

	/**
	 * The number on the slider to place the range first item
	 *
	 * @return
	 */
	public Number getFrom()
	{
		return from;
	}

	/**
	 * The number on the slider to place the range first item
	 *
	 * @param from
	 *
	 * @return
	 */
	public IonRangeSliderOptions setFrom(Number from)
	{
		this.from = from;
		return this;
	}

	/**
	 * The number on the slider to place the second ranger slider
	 *
	 * @return
	 */
	public Number getTo()
	{
		return to;
	}

	/**
	 * The number on the slider to place the second ranger slider
	 *
	 * @param to
	 *
	 * @return
	 */
	public IonRangeSliderOptions setTo(Number to)
	{
		this.to = to;
		return this;
	}

	/**
	 * Whether or not to show a grid
	 *
	 * @return
	 */
	public Boolean getGrid()
	{
		return grid;
	}

	/**
	 * Whether or not to show a grid
	 *
	 * @param grid
	 *
	 * @return
	 */
	public IonRangeSliderOptions setGrid(Boolean grid)
	{
		this.grid = grid;
		return this;
	}

	/**
	 * Any prefix for the number entered
	 *
	 * @return
	 */
	public String getPrefix()
	{
		return prefix;
	}

	/**
	 * Any prefix for the number entered
	 *
	 * @param prefix
	 *
	 * @return
	 */
	public IonRangeSliderOptions setPrefix(String prefix)
	{
		this.prefix = prefix;
		return this;
	}

	/**
	 * Sets the prefix from a single character
	 *
	 * @param prefix
	 *
	 * @return
	 */
	public IonRangeSliderOptions setPrefix(char prefix)
	{
		return setPrefix(String.valueOf(prefix));
	}

	/**
	 * Use a custom range of numbers for the slider
	 *
	 * @return
	 */
	public List<Number> getValues()
	{
		if (values == null)
		{
			values = new ArrayList<>();
		}
		return values;
	}

	/**
	 * Use a custom range of numbers for the slider
	 *
	 * @param values
	 *
	 * @return
	 */
	public IonRangeSliderOptions setValues(List<Number> values)
	{
		this.values = values;
		return this;
	}

	/**
	 * Whether numbers should be beautified
	 *
	 * @return
	 */
	public Boolean getPrettifyEnabled()
	{
		return prettifyEnabled;
	}

	/**
	 * Whether numbers should be beautified
	 *
	 * @param prettifyEnabled
	 *
	 * @return
	 */
	public IonRangeSliderOptions setPrettifyEnabled(Boolean prettifyEnabled)
	{
		this.prettifyEnabled = prettifyEnabled;
		return this;
	}

	/**
	 * Sets a specific thousand separater
	 *
	 * @return
	 */
	public String getPrettifySeparater()
	{
		return prettifySeparater;
	}

	/**
	 * Sets a specific thousand separater
	 *
	 * @param prettifySeparater
	 *
	 * @return
	 */
	public IonRangeSliderOptions setPrettifySeparater(String prettifySeparater)
	{
		this.prettifySeparater = prettifySeparater;
		return this;
	}

	/**
	 * Sets the prettifySeparater from a single character
	 *
	 * @param prettifySeparater
	 *
	 * @return
	 */
	public IonRangeSliderOptions setPrettifySeparater(char prettifySeparater)
	{
		return setPrettifySeparater(String.valueOf(prettifySeparater));
	}

	/**
	 * A custom function used to prettify the numbers
	 *
	 * @return
	 */
	public JavascriptFunction getPrettify()
	{
		return prettify;
	}

	/**
	 * A custom function used to prettify the numbers
	 *
	 * @param prettify
	 *
	 * @return
	 */
	public IonRangeSliderOptions setPrettify(JavascriptFunction prettify)
	{
		this.prettify = prettify;
		return this;
	}

	/**
	 * A given postfix for a number
	 *
	 * @return
	 */
	public String getPostfix()
	{
		return postfix;
	}

	/**
	 * A given postfix for a number
	 *
	 * @param postfix
	 *
	 * @return
	 */
	public IonRangeSliderOptions setPostfix(String postfix)
	{
		this.postfix = postfix;
		return this;
	}

	/**
	 * Sets the postfix from a single character
	 *
	 * @param postfix
	 *
	 * @return
	 */
	public IonRangeSliderOptions setPostfix(char postfix)
	{
		return setPostfix(String.valueOf(postfix));
	}

	/**
	 * A given postfix for the displayed maximum number
	 *
	 * @return
	 */
	public String getMaxPostfix()
	{
		return maxPostfix;
	}

	/**
	 * A given postfix for the displayed maximum number
	 *
	 * @param maxPostfix
	 *
	 * @return
	 */
	public IonRangeSliderOptions setMaxPostfix(String maxPostfix)
	{
		this.maxPostfix = maxPostfix;
		return this;
	}

	/**
	 * Sets the maxPostfix from a single character
	 *
	 * @param maxPostfix
	 *
	 * @return
	 */
	public IonRangeSliderOptions setMaxPostfix(char maxPostfix)
	{
		return setMaxPostfix(String.valueOf(maxPostfix));
	}

	/**
	 * Show the decoration for both min and max in the value field
	 *
	 * @return
	 */
	public Boolean getDecorateBoth()
	{
		return decorateBoth;
	}

	/**
	 * Show the decoration for both min and max in the value field
	 *
	 * @param decorateBoth
	 *
	 * @return
	 */
	public IonRangeSliderOptions setDecorateBoth(Boolean decorateBoth)
	{
		this.decorateBoth = decorateBoth;
		return this;
	}

	/**
	 * Use your own separator symbol with values_separator option. Like →
	 *
	 * @return
	 */
	public String getValueSeparator()
	{
		return valueSeparator;
	}

	/**
	 * Use your own separator symbol with values_separator option. Like →
	 *
	 * @param valueSeparator
	 *
	 * @return
	 */
	public IonRangeSliderOptions setValueSeparator(String valueSeparator)
	{
		this.valueSeparator = valueSeparator;
		return this;
	}

	/**
	 * Hides the min and max
	 *
	 * @return
	 */
	public Boolean getHideMinMax()
	{
		return hideMinMax;
	}

	/**
	 * Hides the min and max
	 *
	 * @param hideMinMax
	 *
	 * @return
	 */
	public IonRangeSliderOptions setHideMinMax(Boolean hideMinMax)
	{
		this.hideMinMax = hideMinMax;
		return this;
	}

	/**
	 * Hides the from and the to
	 *
	 * @return
	 */
	public Boolean getHideFromTo()
	{
		return hideFromTo;
	}

	/**
	 * Hides the from and the to
	 *
	 * @param hideFromTo
	 *
	 * @return
	 */
	public IonRangeSliderOptions setHideFromTo(Boolean hideFromTo)
	{
		this.hideFromTo = hideFromTo;
		return this;
	}

	/**
	 * slider labels are far away outside it's container by default, can fix it with ease if you wish, with force_edges attribute:
	 *
	 * @return
	 */
	public Boolean getForceEdges()
	{
		return forceEdges;
	}

	/**
	 * slider labels are far away outside it's container by default, can fix it with ease if you wish, with force_edges attribute:
	 *
	 * @param forceEdges
	 *
	 * @return
	 */
	public IonRangeSliderOptions setForceEdges(Boolean forceEdges)
	{
		this.forceEdges = forceEdges;
		return this;
	}

	/**
	 * Specify number of steps in grid number
	 *
	 * @return
	 */
	public Number getGridNumber()
	{
		return gridNumber;
	}

	/**
	 * Specify number of steps in grid number
	 *
	 * @param gridNumber
	 *
	 * @return
	 */
	public IonRangeSliderOptions setGridNumber(Number gridNumber)
	{
		this.gridNumber = gridNumber;
		return this;
	}

	/**
	 * Have predefined step? You can snap grid to it:
	 *
	 * @return
	 */
	public Boolean getGridSnap()
	{
		return gridSnap;
	}

	/**
	 * Have predefined step? You can snap grid to it:
	 *
	 * @param gridSnap
	 *
	 * @return
	 */
	public IonRangeSliderOptions setGridSnap(Boolean gridSnap)
	{
		this.gridSnap = gridSnap;
		return this;
	}

	/**
	 * Sometimes you want to forbid dragging one or both handles. Try to move left handle, you can't.
	 *
	 * @return
	 */
	public Boolean getFromFixed()
	{
		return fromFixed;
	}

	/**
	 * Sometimes you want to forbid dragging one or both handles. Try to move left handle, you can't.
	 *
	 * @param fromFixed
	 *
	 * @return
	 */
	public IonRangeSliderOptions setFromFixed(Boolean fromFixed)
	{
		this.fromFixed = fromFixed;
		return this;
	}

	/**
	 * Sometimes you want to forbid dragging one or both handles. Try to move left handle, you can't.
	 *
	 * @return
	 */
	public Boolean getToFixed()
	{
		return toFixed;
	}

	/**
	 * Sometimes you want to forbid dragging one or both handles. Try to move left handle, you can't.
	 *
	 * @param toFixed
	 *
	 * @return
	 */
	public IonRangeSliderOptions setToFixed(Boolean toFixed)
	{
		this.toFixed = toFixed;
		return this;
	}

	/**
	 * Gets the From Minimum
	 *
	 * @return
	 */
	public Number getFromMin()
	{
		return fromMin;
	}

	/**
	 * Sets the from minimum
	 *
	 * @param fromMin
	 *
	 * @return
	 */
	public IonRangeSliderOptions setFromMin(Number fromMin)
	{
		this.fromMin = fromMin;
		return this;
	}

	/**
	 * Gets the from maximum
	 *
	 * @return
	 */
	public Number getFromMax()
	{
		return fromMax;
	}

	/**
	 * Sets the from maximum
	 *
	 * @param fromMax
	 *
	 * @return
	 */
	public IonRangeSliderOptions setFromMax(Number fromMax)
	{
		this.fromMax = fromMax;
		return this;
	}

	/**
	 * Gets the to minimum
	 *
	 * @return
	 */
	public Number getToMin()
	{
		return toMin;
	}

	/**
	 * Sets the to minimum
	 *
	 * @param toMin
	 *
	 * @return
	 */
	public IonRangeSliderOptions setToMin(Number toMin)
	{
		this.toMin = toMin;
		return this;
	}

	/**
	 * Gets the to maximum
	 *
	 * @return
	 */
	public Number getToMax()
	{
		return toMax;
	}

	/**
	 * Sets the to maximum
	 *
	 * @param toMax
	 *
	 * @return
	 */
	public IonRangeSliderOptions setToMax(Number toMax)
	{
		this.toMax = toMax;
		return this;
	}

	/**
	 * If this slider is disabled
	 *
	 * @return
	 */
	public Boolean getDisabled()
	{
		return disabled;
	}

	/**
	 * If the slider is disabled
	 *
	 * @param disabled
	 *
	 * @return
	 */
	public IonRangeSliderOptions setDisabled(Boolean disabled)
	{
		this.disabled = disabled;
		return this;
	}

	/**
	 * If the keyboard can be used
	 *
	 * @return
	 */
	public Boolean getKeyboard()
	{
		return keyboard;
	}

	/**
	 * If the keyboard can be used
	 *
	 * @param keyboard
	 *
	 * @return
	 */
	public IonRangeSliderOptions setKeyboard(Boolean keyboard)
	{
		this.keyboard = keyboard;
		return this;
	}

	/**
	 * The keyboard step to apply
	 *
	 * @return
	 */
	public Number getKeyboardStep()
	{
		return keyboardStep;
	}

	/**
	 * Sets the keyboard step to apply
	 *
	 * @param keyboardStep
	 *
	 * @return
	 */
	public IonRangeSliderOptions setKeyboardStep(Number keyboardStep)
	{
		this.keyboardStep = keyboardStep;
		return this;
	}

	/**
	 * Gets the minimum interval
	 *
	 * @return
	 */
	public Number getMinInterval()
	{
		return minInterval;
	}

	/**
	 * Sets the minimum interval
	 *
	 * @param minInterval
	 *
	 * @return
	 */
	public IonRangeSliderOptions setMinInterval(Number minInterval)
	{
		this.minInterval = minInterval;
		return this;
	}

	/**
	 * Gets the maximum interval
	 *
	 * @return
	 */
	public Number getMaxInterval()
	{
		return maxInterval;
	}

	/**
	 * Sets the maximum interval
	 *
	 * @param maxInterval
	 *
	 * @return
	 */
	public IonRangeSliderOptions setMaxInterval(Number maxInterval)
	{
		this.maxInterval = maxInterval;
		return this;
	}

	/**
	 * Gets the drag interval
	 *
	 * @return
	 */
	public Boolean getDragInterval()
	{
		return dragInterval;
	}

	/**
	 * Sets the drag interval
	 *
	 * @param dragInterval
	 *
	 * @return
	 */
	public IonRangeSliderOptions setDragInterval(Boolean dragInterval)
	{
		this.dragInterval = dragInterval;
		return this;
	}

	/**
	 * The skin to apply
	 *
	 * @return
	 */
	public IonRangeSliderTheme getSkin()
	{
		return skin;
	}

	/**
	 * The skin to apply
	 *
	 * @param skin
	 *
	 * @return
	 */
	public IonRangeSliderOptions setSkin(IonRangeSliderTheme skin)
	{
		this.skin = skin;
		return this;
	}

	/**
	 * Locks the slider so it cannot be moved by the user
	 *
	 * @return
	 */
	public Boolean getBlock()
	{
		return block;
	}

	/**
	 * Locks the slider so it cannot be moved by the user
	 *
	 * @param block
	 *
	 * @return
	 */
	public IonRangeSliderOptions setBlock(Boolean block)
	{
		this.block = block;
		return this;
	}

	/**
	 * Extra css classes added to the slider container
	 *
	 * @return
	 */
	public String getExtraClasses()
	{
		return extraClasses;
	}

	/**
	 * Extra css classes added to the slider container
	 *
	 * @param extraClasses
	 *
	 * @return
	 */
	public IonRangeSliderOptions setExtraClasses(String extraClasses)
	{
		this.extraClasses = extraClasses;
		return this;
	}

	/**
	 * Centres the grid labels on their ticks
	 *
	 * @return
	 */
	public Boolean getGridMargin()
	{
		return gridMargin;
	}

	/**
	 * Centres the grid labels on their ticks
	 *
	 * @param gridMargin
	 *
	 * @return
	 */
	public IonRangeSliderOptions setGridMargin(Boolean gridMargin)
	{
		this.gridMargin = gridMargin;
		return this;
	}

	/**
	 * Prefix of the minimum label
	 *
	 * @return
	 */
	public String getMinPrefix()
	{
		return minPrefix;
	}

	/**
	 * Prefix of the minimum label
	 *
	 * @param minPrefix
	 *
	 * @return
	 */
	public IonRangeSliderOptions setMinPrefix(String minPrefix)
	{
		this.minPrefix = minPrefix;
		return this;
	}

	/**
	 * Prefix of the maximum label
	 *
	 * @return
	 */
	public String getMaxPrefix()
	{
		return maxPrefix;
	}

	/**
	 * Prefix of the maximum label
	 *
	 * @param maxPrefix
	 *
	 * @return
	 */
	public IonRangeSliderOptions setMaxPrefix(String maxPrefix)
	{
		this.maxPrefix = maxPrefix;
		return this;
	}

	/**
	 * Allows the handles to be dragged past the from and to limits
	 *
	 * @return
	 */
	public Boolean getDragOverLimit()
	{
		return dragOverLimit;
	}

	/**
	 * Allows the handles to be dragged past the from and to limits
	 *
	 * @param dragOverLimit
	 *
	 * @return
	 */
	public IonRangeSliderOptions setDragOverLimit(Boolean dragOverLimit)
	{
		this.dragOverLimit = dragOverLimit;
		return this;
	}

	/**
	 * Shows a shadow for the from limit
	 *
	 * @return
	 */
	public Boolean getFromShadow()
	{
		return fromShadow;
	}

	/**
	 * Shows a shadow for the from limit
	 *
	 * @param fromShadow
	 *
	 * @return
	 */
	public IonRangeSliderOptions setFromShadow(Boolean fromShadow)
	{
		this.fromShadow = fromShadow;
		return this;
	}

	/**
	 * Shows a shadow for the to limit
	 *
	 * @return
	 */
	public Boolean getToShadow()
	{
		return toShadow;
	}

	/**
	 * Shows a shadow for the to limit
	 *
	 * @param toShadow
	 *
	 * @return
	 */
	public IonRangeSliderOptions setToShadow(Boolean toShadow)
	{
		this.toShadow = toShadow;
		return this;
	}

	/**
	 * Validates the numeric range before it is rendered.
	 * <ul>
	 * <li>A non finite min, max, from or to is rejected</li>
	 * <li>A min that is greater than the max is rejected with an {@link IllegalArgumentException}</li>
	 * <li>A from or to outside of min..max is clamped into the range, which is what the library does on the client</li>
	 * <li>On a double slider a from that is greater than the to is rejected</li>
	 * </ul>
	 *
	 * @return this
	 *
	 * @throws IllegalArgumentException
	 * 		when the range cannot be rendered
	 */
	public IonRangeSliderOptions validate()
	{
		requireFinite("min", min);
		requireFinite("max", max);
		requireFinite("from", from);
		requireFinite("to", to);
		if (min != null && max != null && min.doubleValue() > max.doubleValue())
		{
			throw new IllegalArgumentException("Ion Range Slider min (" + min + ") must not be greater than max (" + max + ")");
		}
		from = clamp(from);
		to = clamp(to);
		if (type == IonRangeSliderTypes.Double && from != null && to != null && from.doubleValue() > to.doubleValue())
		{
			throw new IllegalArgumentException("Ion Range Slider from (" + from + ") must not be greater than to (" + to + ")");
		}
		return this;
	}

	private Number clamp(Number value)
	{
		if (value == null)
		{
			return null;
		}
		if (max != null && value.doubleValue() > max.doubleValue())
		{
			return max;
		}
		if (min != null && value.doubleValue() < min.doubleValue())
		{
			return min;
		}
		return value;
	}

	private static void requireFinite(String name, Number value)
	{
		if (value != null && (Double.isNaN(value.doubleValue()) || Double.isInfinite(value.doubleValue())))
		{
			throw new IllegalArgumentException("Ion Range Slider " + name + " must be a finite number but was " + value);
		}
	}
}
