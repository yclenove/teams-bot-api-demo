package com.example.teamsbot.card.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

import java.util.Map;

/**
 * Adaptive Card actions 基类。
 */
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.EXISTING_PROPERTY, property = "type", visible = true)
@JsonSubTypes({
        @JsonSubTypes.Type(value = ActionSubmit.class, name = "Action.Submit"),
        @JsonSubTypes.Type(value = ActionOpenUrl.class, name = "Action.OpenUrl")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
public abstract class CardAction {

    private String type;
    private String title;

    protected CardAction(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
