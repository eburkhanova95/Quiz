package org.example.service;

import org.example.model.Question;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class QuizManager {
    private List<Question> questions;

    public QuizManager() {
        this.questions = new ArrayList<>();
        initQuestions();
    }

    private void initQuestions() {
        questions.add(new Question("Кто из героев сказки «Колобок» первым встретился главному герою?", 
                Arrays.asList("Заяц", "Волк", "Медведь", "Лиса"), 0));
        questions.add(new Question("Как звали девочку, которая попала в дом к трем медведям?", 
                Arrays.asList("Маша", "Даша", "Аленушка", "Настенька"), 0));
        questions.add(new Question("Какой предмет потеряла Золушка на балу?", 
                Arrays.asList("Серьгу", "Кольцо", "Хрустальную туфельку", "Шелковый платок"), 2));
        questions.add(new Question("Из чего был сделан домик самого ленивого поросенка в сказке «Три поросенка»?", 
                Arrays.asList("Из камня", "Из веток", "Из соломы", "Из глины"), 2));
        questions.add(new Question("Кто помог вытащить Репку после того, как позвали Внучку?", 
                Arrays.asList("Бабка", "Дедка", "Жучка", "Кошка"), 2));
        questions.add(new Question("Как звали деревянного мальчика с длинным носом в сказке А. Толстого?", 
                Arrays.asList("Чиполлино", "Буратино", "Пьеро", "Артемон"), 1));
        questions.add(new Question("В какой сказке принцесса уколола палец о веретено и уснула?", 
                Arrays.asList("Белоснежка", "Золушка", "Спящая красавица", "Рапунцель"), 2));
        questions.add(new Question("Какой транспорт использовал Емеля в сказке «По щучьему велению»?", 
                Arrays.asList("Сани", "Ковер-самолет", "Печку", "Сапоги-скороходы"), 2));
        questions.add(new Question("Кто был лучшим другом Крокодила Гены?", 
                Arrays.asList("Шапокляк", "Чебурашка", "Карлсон", "Винни-Пух"), 1));
        questions.add(new Question("Что разбила мышка своим хвостиком в сказке «Курочка Ряба»?", 
                Arrays.asList("Вазу", "Тарелку", "Золотое яйцо", "Окно"), 2));
    }

    public List<Question> getQuestions() {
        return questions;
    }

    public int getTotalQuestions() {
        return questions.size();
    }

    public Question getQuestion(int index) {
        if (index >= 0 && index < questions.size()) {
            return questions.get(index);
        }
        return null;
    }
}

