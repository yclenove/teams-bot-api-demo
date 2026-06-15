package com.example.teamsbot.card.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;

/**
 * Adaptive Card 根对象。
 * 对应 JSON：{ "type": "AdaptiveCard", "version": "1.5", "body": [...], "actions": [...] }
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AdaptiveCard {

    private String type = "AdaptiveCard";
    private String version = "1.5";
    private List<CardElement> body = new ArrayList<>();
    private List<CardAction> actions = new ArrayList<>();

    @JsonProperty("$schema")
    private String schema = "http://adaptivecards.io/schemas/adaptive-card.json";

    public static AdaptiveCard create() {
        return new AdaptiveCard();
    }

    public AdaptiveCard addBody(CardElement element) {
        this.body.add(element);
        return this;
    }

    public AdaptiveCard addAction(CardAction action) {
        this.actions.add(action);
        return this;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public List<CardElement> getBody() {
        return body;
    }

    public void setBody(List<CardElement> body) {
        this.body = body;
    }

    public List<CardAction> getActions() {
        return actions;
    }

    public void setActions(List<CardAction> actions) {
        this.actions = actions;
    }

    public String getSchema() {
        return schema;
    }

    public void setSchema(String schema) {
        this.schema = schema;
    }
}
