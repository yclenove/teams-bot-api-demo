package com.example.teamsbot.card.builder;

import com.example.teamsbot.card.model.*;

/**
 * 常用 Adaptive Card 构建器。
 */
public final class CardBuilders {

    private CardBuilders() {
    }

    /**
     * WorkTracker 新建任务表单 Card（与用户示例一致）。
     */
    public static AdaptiveCard workTrackerNewTaskForm(String defaultLegalEntity) {
        String entity = defaultLegalEntity != null ? defaultLegalEntity : "";

        TextBlock title = TextBlock.of("WorkTracker - New Task")
                .size("Large")
                .margin("0 0 12px 0");
        title.setWeight("Bolder");

        InputChoiceSet taskType = InputChoiceSet.create("taskType", "Task Type")
                .filtered()
                .required(true)
                .placeholder("Please select")
                .addChoices("KYC", "Contract", "DDR");

        InputText legalEntity = InputText.create("legalEntity", "Legal Entity")
                .required(true)
                .placeholder("Please input")
                .value(entity);

        InputChoiceSet operateType = InputChoiceSet.create("operateType", "Operate Type")
                .filtered()
                .required(true)
                .placeholder("Please select")
                .addChoices("New", "Update", "CDD", "Query", "Renew");

        TextBlock note = TextBlock.of(
                "Note:\n**New** - Initiate new KYC process for a company\n"
                        + "**Update** - Update existing SRD company details\n"
                        + "**CDD** - Facilitate other company's KYC process on Trafigura GC\n"
                        + "**Query** - Get additional information on company\n"
                        + "**Renew** - Re-activate company KYC who's KYC status is inactive in SRD")
                .size("Small")
                .subtle(true)
                .wrap(true)
                .margin("-4px 0 12px 0");

        ActionSubmit submit = ActionSubmit.create("Submit")
                .data("formType", "operateSubmit");

        return AdaptiveCard.create()
                .addBody(title)
                .addBody(taskType)
                .addBody(legalEntity)
                .addBody(operateType)
                .addBody(note)
                .addAction(submit);
    }

    /**
     * 审批卡片：展示 FactSet + 同意/拒绝按钮。
     */
    public static AdaptiveCard approvalCard(String requestId, String applicant, String amount, String reason) {
        FactSet facts = FactSet.create()
                .addFact("Request ID", requestId)
                .addFact("Applicant", applicant)
                .addFact("Amount", amount)
                .addFact("Reason", reason);

        ActionSubmit approve = ActionSubmit.create("Approve")
                .data("action", "approve")
                .data("requestId", requestId);
        ActionSubmit reject = ActionSubmit.create("Reject")
                .data("action", "reject")
                .data("requestId", requestId);

        TextBlock approvalTitle = TextBlock.of("Approval Request").size("Large");
        approvalTitle.setWeight("Bolder");

        return AdaptiveCard.create()
                .addBody(approvalTitle)
                .addBody(facts)
                .addAction(approve)
                .addAction(reject);
    }

    /**
     * 任务状态通知卡片：只读展示 + 打开详情链接。
     */
    public static AdaptiveCard taskStatusCard(String taskId, String status, String detailUrl) {
        Container container = Container.create()
                .emphasis()
                .addItem(FactSet.create()
                        .addFact("Task ID", taskId)
                        .addFact("Status", status));

        return AdaptiveCard.create()
                .addBody(TextBlock.of("Task Status Update").size("Medium"))
                .addBody(container)
                .addAction(ActionOpenUrl.create("View Details", detailUrl));
    }
}
