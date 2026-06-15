package com.example.teamsbot.card.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

/**
 * Adaptive Card body 元素基类，通过 type 字段做多态序列化。
 */
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.EXISTING_PROPERTY, property = "type", visible = true)
@JsonSubTypes({
        @JsonSubTypes.Type(value = TextBlock.class, name = "TextBlock"),
        @JsonSubTypes.Type(value = InputText.class, name = "Input.Text"),
        @JsonSubTypes.Type(value = InputChoiceSet.class, name = "Input.ChoiceSet"),
        @JsonSubTypes.Type(value = InputToggle.class, name = "Input.Toggle"),
        @JsonSubTypes.Type(value = FactSet.class, name = "FactSet"),
        @JsonSubTypes.Type(value = Container.class, name = "Container")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
public abstract class CardElement {

    private String type;

    protected CardElement(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
