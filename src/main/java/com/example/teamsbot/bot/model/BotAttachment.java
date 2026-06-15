package com.example.teamsbot.bot.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.example.teamsbot.card.model.AdaptiveCard;

/**
 * Bot Framework Activity 中的「Attachment（附件）」。
 *
 * <p>Attachment 是 Activity 里携带富媒体内容的槽位，由两部分组成：
 * <ul>
 *   <li>{@code contentType}：内容类型。Adaptive Card 固定为 {@link BotActivityResponse#CONTENT_TYPE_ADAPTIVE}</li>
 *   <li>{@code content}：具体内容。Adaptive Card 场景下为 Card JSON 对象</li>
 * </ul>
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
