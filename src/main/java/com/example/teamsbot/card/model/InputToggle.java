package com.example.teamsbot.card.model;

import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Input.Toggle 开关输入。
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class InputToggle extends CardElement {

    private String id;
    private String title;
    private String value;
    private String valueOn = "true";
    private String valueOff = "false";
    private Boolean wrap;

    public InputToggle() {
        super("Input.Toggle");
    }

    public static InputToggle create(String id, String title) {
        InputToggle input = new InputToggle();
        input.setId(id);
        input.setTitle(title);
        return input;
    }

    public InputToggle defaultOn(boolean on) {
        this.value = on ? valueOn : valueOff;
        return this;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public String getValueOn() {
        return valueOn;
    }

    public void setValueOn(String valueOn) {
        this.valueOn = valueOn;
    }

    public String getValueOff() {
        return valueOff;
    }

    public void setValueOff(String valueOff) {
        this.valueOff = valueOff;
    }

    public Boolean getWrap() {
        return wrap;
    }

    public void setWrap(Boolean wrap) {
        this.wrap = wrap;
    }
}
