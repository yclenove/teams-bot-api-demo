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
 * Adaptive Card 查询接口：返回 Card JSON 本体（最常见契约）。
 */
@RestController
@RequestMapping("/api/teams/cards")
public class CardController {

    /**
     * GET /api/teams/cards/work-tracker?legalEntity=公司1
     * 返回 WorkTracker 新建任务表单 Adaptive Card。
     */
    @GetMapping("/work-tracker")
    public ApiResponse<AdaptiveCard> getWorkTrackerCard(
            @RequestParam(defaultValue = "公司1") String legalEntity) {
        AdaptiveCard card = CardBuilders.workTrackerNewTaskForm(legalEntity);
        return ApiResponse.ok(card);
    }

    /**
     * GET /api/teams/cards/approval?requestId=R001&applicant=Alice&amount=1000&reason=Travel
     * 返回审批卡片。
     */
    @GetMapping("/approval")
    public ApiResponse<AdaptiveCard> getApprovalCard(
            @RequestParam(defaultValue = "R001") String requestId,
            @RequestParam(defaultValue = "Alice") String applicant,
            @RequestParam(defaultValue = "1000 USD") String amount,
            @RequestParam(defaultValue = "Business travel") String reason) {
        return ApiResponse.ok(CardBuilders.approvalCard(requestId, applicant, amount, reason));
    }

    /**
     * GET /api/teams/cards/task-status?taskId=T001&status=Completed&detailUrl=https://example.com
     * 返回任务状态通知卡片。
     */
    @GetMapping("/task-status")
    public ApiResponse<AdaptiveCard> getTaskStatusCard(
            @RequestParam(defaultValue = "T001") String taskId,
            @RequestParam(defaultValue = "Completed") String status,
            @RequestParam(defaultValue = "https://example.com/tasks/T001") String detailUrl) {
        return ApiResponse.ok(CardBuilders.taskStatusCard(taskId, status, detailUrl));
    }
}
