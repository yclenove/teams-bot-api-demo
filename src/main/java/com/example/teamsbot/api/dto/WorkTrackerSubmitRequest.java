package com.example.teamsbot.api.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * WorkTracker 表单提交 DTO。
 * 用户点击 Action.Submit 后，上游 Bot 解析 activity.value 并转发到本接口。
 */
public class WorkTrackerSubmitRequest {

    @NotBlank
    private String taskType;

    @NotBlank
    private String legalEntity;

    @NotBlank
    private String operateType;

    private String formType;

    /** Teams 会话上下文，由上游 Bot 透传 */
    private String conversationId;
    private String userId;
    private String userName;

    public String getTaskType() {
        return taskType;
    }

    public void setTaskType(String taskType) {
        this.taskType = taskType;
    }

    public String getLegalEntity() {
        return legalEntity;
    }

    public void setLegalEntity(String legalEntity) {
        this.legalEntity = legalEntity;
    }

    public String getOperateType() {
        return operateType;
    }

    public void setOperateType(String operateType) {
        this.operateType = operateType;
    }

    public String getFormType() {
        return formType;
    }

    public void setFormType(String formType) {
        this.formType = formType;
    }

    public String getConversationId() {
        return conversationId;
    }

    public void setConversationId(String conversationId) {
        this.conversationId = conversationId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }
}
