package com.example.teamsbot.card.model;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.ArrayList;
import java.util.List;

/**
 * Input.Text 单行/多行文本输入。
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class InputText extends CardElement {

    private String id;
    private String label;
    private String placeholder;
    private String value;
    private Boolean isRequired;
    private Boolean isMultiline;
    private String maxLength;

    public InputText() {
        super("Input.Text");
    }

    public static InputText create(String id, String label) {
        InputText input = new InputText();
        input.setId(id);
        input.setLabel(label);
        return input;
    }

    public InputText required(boolean required) {
        this.isRequired = required;
        return this;
    }

    public InputText placeholder(String placeholder) {
        this.placeholder = placeholder;
        return this;
    }

    public InputText value(String value) {
        this.value = value;
        return this;
    }

    public InputText multiline(boolean multiline) {
        this.isMultiline = multiline;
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

    public String getPlaceholder() {
        return placeholder;
    }

    public void setPlaceholder(String placeholder) {
        this.placeholder = placeholder;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public Boolean getIsRequired() {
        return isRequired;
    }

    public void setIsRequired(Boolean isRequired) {
        this.isRequired = isRequired;
    }

    public Boolean getIsMultiline() {
        return isMultiline;
    }

    public void setIsMultiline(Boolean isMultiline) {
        this.isMultiline = isMultiline;
    }

    public String getMaxLength() {
        return maxLength;
    }

    public void setMaxLength(String maxLength) {
        this.maxLength = maxLength;
    }
}
