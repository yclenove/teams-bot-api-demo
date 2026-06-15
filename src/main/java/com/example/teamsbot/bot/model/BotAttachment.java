package com.example.teamsbot.bot.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.example.teamsbot.card.model.AdaptiveCard;

/**
 * Bot Attachment，content 为 Adaptive Card 对象。
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class BotAttachment {

    private String contentType;
    private Object content;

    public static BotAttachment adaptiveCard(AdaptiveCard card) {
        BotAttachment attachment = new BotAttachment();
        attachment.contentType = BotActivityResponse.CONTENT_TYPE_ADAPTIVE;
        attachment.content = card;
        return attachment;
    }

    public String getContentType() {
        return contentType;
    }

    public void setContentType(String contentType) {
        this.contentType = contentType;
    }

    public Object getContent() {
        return content;
    }

    public void setContent(Object content) {
        this.content = content;
    }
}
