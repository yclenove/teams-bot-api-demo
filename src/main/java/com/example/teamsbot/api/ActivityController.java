package com.example.teamsbot.api;

import com.example.teamsbot.api.dto.ApiResponse;
import com.example.teamsbot.bot.model.BotActivityResponse;
import com.example.teamsbot.card.builder.CardBuilders;
import com.example.teamsbot.card.model.AdaptiveCard;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Bot Activity 信封接口：上游 Bot 可直接转发给 Teams。
 */
@RestController
@RequestMapping("/api/teams/activities")
public class ActivityController {

    /**
     * GET /api/teams/activities/work-tracker?legalEntity=公司1
     * 返回带 Attachment 的完整 Bot message Activity。
     */
    @GetMapping("/work-tracker")
    public ApiResponse<BotActivityResponse> getWorkTrackerActivity(
            @RequestParam(defaultValue = "公司1") String legalEntity) {
        AdaptiveCard card = CardBuilders.workTrackerNewTaskForm(legalEntity);
        return ApiResponse.ok(BotActivityResponse.messageWithCard(card));
    }

    /**
     * GET /api/teams/activities/text?text=Hello
     * 返回纯文本 message Activity。
     */
    @GetMapping("/text")
    public ApiResponse<BotActivityResponse> getTextActivity(
            @RequestParam(defaultValue = "Hello from downstream API") String text) {
        return ApiResponse.ok(BotActivityResponse.textMessage(text));
    }
}
