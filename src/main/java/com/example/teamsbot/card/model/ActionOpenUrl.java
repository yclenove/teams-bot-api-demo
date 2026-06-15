package com.example.teamsbot.card.model;

import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Action.OpenUrl 打开链接按钮。
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ActionOpenUrl extends CardAction {

    private String url;

    public ActionOpenUrl() {
        super("Action.OpenUrl");
    }

    public static ActionOpenUrl create(String title, String url) {
        ActionOpenUrl action = new ActionOpenUrl();
        action.setTitle(title);
        action.setUrl(url);
        return action;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}
