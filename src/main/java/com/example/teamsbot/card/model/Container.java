package com.example.teamsbot.card.model;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.ArrayList;
import java.util.List;

/**
 * Container 容器，可嵌套多个 body 元素。
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Container extends CardElement {

    private List<CardElement> items = new ArrayList<>();
    private String style;
    private Boolean bleed;
    private Boolean separator;

    public Container() {
        super("Container");
    }

    public static Container create() {
        return new Container();
    }

    public Container addItem(CardElement element) {
        this.items.add(element);
        return this;
    }

    public Container emphasis() {
        this.style = "emphasis";
        return this;
    }

    public List<CardElement> getItems() {
        return items;
    }

    public void setItems(List<CardElement> items) {
        this.items = items;
    }

    public String getStyle() {
        return style;
    }

    public void setStyle(String style) {
        this.style = style;
    }

    public Boolean getBleed() {
        return bleed;
    }

    public void setBleed(Boolean bleed) {
        this.bleed = bleed;
    }

    public Boolean getSeparator() {
        return separator;
    }

    public void setSeparator(Boolean separator) {
        this.separator = separator;
    }
}
