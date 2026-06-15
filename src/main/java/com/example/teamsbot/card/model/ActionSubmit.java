package com.example.teamsbot.card.model;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.HashMap;
import java.util.Map;

/**
 * Action.Submit 提交按钮，Teams 会将 Input 值与 data 合并回传给 Bot。
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ActionSubmit extends CardAction {

    private Map<String, Object> data = new HashMap<>();
    private String associatedInputs = "auto";

    public ActionSubmit() {
        super("Action.Submit");
    }

    public static ActionSubmit create(String title) {
        ActionSubmit action = new ActionSubmit();
        action.setTitle(title);
        return action;
    }

    public ActionSubmit data(String key, Object value) {
        this.data.put(key, value);
        return this;
    }

    public ActionSubmit data(Map<String, Object> data) {
        this.data.putAll(data);
        return this;
    }

    public Map<String, Object> getData() {
        return data;
    }

    public void setData(Map<String, Object> data) {
        this.data = data;
    }

    public String getAssociatedInputs() {
        return associatedInputs;
    }

    public void setAssociatedInputs(String associatedInputs) {
        this.associatedInputs = associatedInputs;
    }
}
