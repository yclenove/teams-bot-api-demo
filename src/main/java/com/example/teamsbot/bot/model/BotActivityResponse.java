package com.example.teamsbot.bot.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.example.teamsbot.card.model.AdaptiveCard;

import java.util.ArrayList;
import java.util.List;

/**
 * Bot Framework Activity 简化信封，供上游 Bot 直接转发。
 * 完整类型可参考 com.microsoft.bot.schema.Activity。
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class BotActivityResponse {

    public static final String CONTENT_TYPE_ADAPTIVE = "application/vnd.microsoft.card.adaptive";

    private String type = "message";
    private String text;
    private List<BotAttachment> attachments = new ArrayList<>();

    public static BotActivityResponse messageWithCard(AdaptiveCard card) {
        BotActivityResponse response = new BotActivityResponse();
        response.attachments.add(BotAttachment.adaptiveCard(card));
        return response;
    }

    public static BotActivityResponse textMessage(String text) {
        BotActivityResponse response = new BotActivityResponse();
        response.text = text;
        return response;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public List<BotAttachment> getAttachments() {
        return attachments;
    }

    public void setAttachments(List<BotAttachment> attachments) {
        this.attachments = attachments;
    }
}
