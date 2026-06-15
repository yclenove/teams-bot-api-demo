package com.example.teamsbot.bot.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.example.teamsbot.card.model.AdaptiveCard;

import java.util.ArrayList;
import java.util.List;

/**
 * Bot Framework「Activity 信封」的简化 Java 表示。
 *
 * <p><b>什么是 Activity？</b> Bot Framework 里每一次消息交互的 JSON 单元（用户发言、Bot 回复、按钮点击等）。
 *
 * <p><b>为什么叫「信封」？</b> Activity 是外层容器，里面可以装：
 * <ul>
 *   <li>纯文字（{@code text} 字段）</li>
 *   <li>或附件列表（{@code attachments}），例如 Adaptive Card</li>
 * </ul>
 * 比喻成信封：Card 是信纸，Activity 是信封。
 *
 * <p>上游 Bot 若约定「你返回完整 message JSON」，可使用本类构造响应。
 * 若约定「只返回 Card 本体」，则不需要本类，直接返回 {@link AdaptiveCard} 即可。
 *
 * <p>Microsoft 完整协议类：{@code com.microsoft.bot.schema.Activity}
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
