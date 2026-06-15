package com.example.teamsbot.card.model;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.ArrayList;
import java.util.List;

/**
 * FactSet 键值对展示，常用于审批详情、任务摘要。
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class FactSet extends CardElement {

    private List<Fact> facts = new ArrayList<>();

    public FactSet() {
        super("FactSet");
    }

    public static FactSet create() {
        return new FactSet();
    }

    public FactSet addFact(String title, String value) {
        this.facts.add(new Fact(title, value));
        return this;
    }

    public List<Fact> getFacts() {
        return facts;
    }

    public void setFacts(List<Fact> facts) {
        this.facts = facts;
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class Fact {
        private String title;
        private String value;

        public Fact() {
        }

        public Fact(String title, String value) {
            this.title = title;
            this.value = value;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getValue() {
            return value;
        }

        public void setValue(String value) {
            this.value = value;
        }
    }
}
