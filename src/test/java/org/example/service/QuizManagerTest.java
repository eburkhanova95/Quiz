package org.example.service;

import org.example.model.Question;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class QuizManagerTest {
    private QuizManager quizManager;

    @BeforeEach
    void setUp() {
        quizManager = new QuizManager();
    }

    @Test
    void testInitQuestions() {
        assertEquals(10, quizManager.getTotalQuestions());
    }

    @Test
    void testGetQuestion() {
        Question firstQuestion = quizManager.getQuestion(0);
        assertNotNull(firstQuestion);
        assertEquals("Кто из героев сказки «Колобок» первым встретился главному герою?", firstQuestion.getText());
        assertTrue(firstQuestion.isCorrect(0));
        assertFalse(firstQuestion.isCorrect(1));
    }

    @Test
    void testGetQuestionOutOfBounds() {
        assertNull(quizManager.getQuestion(-1));
        assertNull(quizManager.getQuestion(10));
    }
}

