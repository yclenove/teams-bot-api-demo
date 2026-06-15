package com.example.teamsbot.card.model;

import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * TextBlock 文本块元素。
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TextBlock extends CardElement {

    private String text;
    private String size;
    private String weight;
    private String color;
    private Boolean wrap;
    private Boolean isSubtle;
    private String margin;
    private String spacing;

    public TextBlock() {
        super("TextBlock");
    }

    public static TextBlock of(String text) {
        TextBlock block = new TextBlock();
        block.setText(text);
        return block;
    }

    public TextBlock bold(String text) {
        this.text = text;
        this.weight = "Bolder";
        return this;
    }

    public TextBlock size(String size) {
        this.size = size;
        return this;
    }

    public TextBlock wrap(boolean wrap) {
        this.wrap = wrap;
        return this;
    }

    public TextBlock subtle(boolean subtle) {
        this.isSubtle = subtle;
        return this;
    }

    public TextBlock margin(String margin) {
        this.margin = margin;
        return this;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getWeight() {
        return weight;
    }

    public void setWeight(String weight) {
        this.weight = weight;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public Boolean getWrap() {
        return wrap;
    }

    public void setWrap(Boolean wrap) {
        this.wrap = wrap;
    }

    public Boolean getIsSubtle() {
        return isSubtle;
    }

    public void setIsSubtle(Boolean isSubtle) {
        this.isSubtle = isSubtle;
    }

    public String getMargin() {
        return margin;
    }

    public void setMargin(String margin) {
        this.margin = margin;
    }

    public String getSpacing() {
        return spacing;
    }

    public void setSpacing(String spacing) {
        this.spacing = spacing;
    }
}
