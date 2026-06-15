package com.example.teamsbot.api;

import com.example.teamsbot.api.dto.ApiResponse;
import com.example.teamsbot.api.dto.ApprovalActionRequest;
import com.example.teamsbot.api.dto.WorkTrackerSubmitRequest;
import com.example.teamsbot.card.builder.CardBuilders;
import com.example.teamsbot.card.model.AdaptiveCard;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;

/**
 * 表单/动作提交接口：上游 Bot 收到 Action.Submit 后调用。
 */
@RestController
@RequestMapping("/api/teams/actions")
public class ActionController {

    /**
     * POST /api/teams/actions/work-tracker/submit
     * 处理 WorkTracker 表单提交，返回确认 Card。
     */
    @PostMapping("/work-tracker/submit")
    public ApiResponse<AdaptiveCard> submitWorkTracker(@Valid @RequestBody WorkTrackerSubmitRequest request) {
        String taskId = "WT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        AdaptiveCard confirmCard = AdaptiveCard.create()
                .addBody(com.example.teamsbot.card.model.TextBlock.of("Task Created Successfully").size("Large"))
                .addBody(com.example.teamsbot.card.model.FactSet.create()
                        .addFact("Task ID", taskId)
                        .addFact("Task Type", request.getTaskType())
                        .addFact("Legal Entity", request.getLegalEntity())
                        .addFact("Operate Type", request.getOperateType())
                        .addFact("Created By", request.getUserName() != null ? request.getUserName() : "Unknown"));

        return ApiResponse.ok(confirmCard);
    }

    /**
     * POST /api/teams/actions/approval
     * 处理审批同意/拒绝。
     */
    @PostMapping("/approval")
    public ApiResponse<Map<String, Object>> handleApproval(@Valid @RequestBody ApprovalActionRequest request) {
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("requestId", request.getRequestId());
        result.put("action", request.getAction());
        result.put("status", "approve".equalsIgnoreCase(request.getAction()) ? "APPROVED" : "REJECTED");
        result.put("processedAt", java.time.Instant.now().toString());
        return ApiResponse.ok(result);
    }
}
