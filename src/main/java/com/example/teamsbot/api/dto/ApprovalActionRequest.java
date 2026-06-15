package com.example.teamsbot.api.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * 审批动作提交 DTO。
 */
public class ApprovalActionRequest {

    @NotBlank
    private String action;

    @NotBlank
    private String requestId;

    private String comment;
    private String userId;

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }
}
