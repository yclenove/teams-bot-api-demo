package com.example.teamsbot.card.model;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.ArrayList;
import java.util.List;

/**
 * Input.ChoiceSet 下拉/单选/多选输入。
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class InputChoiceSet extends CardElement {

    private String id;
    private String label;
    private String style;
    private String placeholder;
    private Boolean isRequired;
    private Boolean isMultiSelect;
    private String value;
    private List<Choice> choices = new ArrayList<>();

    public InputChoiceSet() {
        super("Input.ChoiceSet");
    }

    public static InputChoiceSet create(String id, String label) {
        InputChoiceSet input = new InputChoiceSet();
        input.setId(id);
        input.setLabel(label);
        return input;
    }

    public InputChoiceSet filtered() {
        this.style = "filtered";
        return this;
    }

    public InputChoiceSet compact() {
        this.style = "compact";
        return this;
    }

    public InputChoiceSet expanded() {
        this.style = "expanded";
        return this;
    }

    public InputChoiceSet required(boolean required) {
        this.isRequired = required;
        return this;
    }

    public InputChoiceSet placeholder(String placeholder) {
        this.placeholder = placeholder;
        return this;
    }

    public InputChoiceSet addChoice(String title, String value) {
        this.choices.add(new Choice(title, value));
        return this;
    }

    public InputChoiceSet addChoices(String... options) {
        for (String option : options) {
            addChoice(option, option);
        }
        return this;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getStyle() {
        return style;
    }

    public void setStyle(String style) {
        this.style = style;
    }

    public String getPlaceholder() {
        return placeholder;
    }

    public void setPlaceholder(String placeholder) {
        this.placeholder = placeholder;
    }

    public Boolean getIsRequired() {
        return isRequired;
    }

    public void setIsRequired(Boolean isRequired) {
        this.isRequired = isRequired;
    }

    public Boolean getIsMultiSelect() {
        return isMultiSelect;
    }

    public void setIsMultiSelect(Boolean isMultiSelect) {
        this.isMultiSelect = isMultiSelect;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public List<Choice> getChoices() {
        return choices;
    }

    public void setChoices(List<Choice> choices) {
        this.choices = choices;
    }

    /**
     * ChoiceSet 选项项。
     */
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class Choice {
        private String title;
        private String value;

        public Choice() {
        }

        public Choice(String title, String value) {
            this.title = title;
            this.value = value;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getValue() {
            return value;
        }

        public void setValue(String value) {
            this.value = value;
        }
    }
}
