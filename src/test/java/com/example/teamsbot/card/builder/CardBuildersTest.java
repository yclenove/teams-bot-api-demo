package com.example.teamsbot.card.builder;

import com.example.teamsbot.card.model.AdaptiveCard;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CardBuildersTest {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Test
    void workTrackerCardShouldContainRequiredFields() throws Exception {
        AdaptiveCard card = CardBuilders.workTrackerNewTaskForm("公司1");
        String json = objectMapper.writeValueAsString(card);

        assertTrue(json.contains("WorkTracker - New Task"));
        assertTrue(json.contains("Input.ChoiceSet"));
        assertTrue(json.contains("legalEntity"));
        assertTrue(json.contains("operateSubmit"));
        assertEquals("AdaptiveCard", card.getType());
        assertEquals(5, card.getBody().size());
        assertEquals(1, card.getActions().size());
    }
}
