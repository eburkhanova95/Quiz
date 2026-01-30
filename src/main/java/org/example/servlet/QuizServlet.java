package org.example.servlet;

import org.example.model.Question;
import org.example.service.QuizManager;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/quiz")
public class QuizServlet extends HttpServlet {
    private QuizManager quizManager;

    @Override
    public void init() throws ServletException {
        quizManager = new QuizManager();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        String action = req.getParameter("action");

        if ("restart".equals(action)) {
            session.invalidate();
            resp.sendRedirect("index.jsp");
            return;
        }

        Integer currentQuestionIndex = (Integer) session.getAttribute("currentQuestionIndex");
        if (currentQuestionIndex == null) {
            currentQuestionIndex = 0;
            session.setAttribute("currentQuestionIndex", currentQuestionIndex);
            session.setAttribute("score", 0);
        }

        if (currentQuestionIndex >= quizManager.getTotalQuestions()) {
            req.getRequestDispatcher("/WEB-INF/results.jsp").forward(req, resp);
        } else {
            Question question = quizManager.getQuestion(currentQuestionIndex);
            req.setAttribute("question", question);
            req.setAttribute("questionNum", currentQuestionIndex + 1);
            req.getRequestDispatcher("/WEB-INF/quiz.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        Integer currentQuestionIndex = (Integer) session.getAttribute("currentQuestionIndex");
        Integer score = (Integer) session.getAttribute("score");

        if (currentQuestionIndex == null) {
            resp.sendRedirect("index.jsp");
            return;
        }

        String answerParam = req.getParameter("answer");
        if (answerParam != null) {
            int answerIndex = Integer.parseInt(answerParam);
            Question question = quizManager.getQuestion(currentQuestionIndex);
            if (question.isCorrect(answerIndex)) {
                score++;
            }
            session.setAttribute("score", score);
            session.setAttribute("currentQuestionIndex", currentQuestionIndex + 1);
        }

        resp.sendRedirect("quiz");
    }
}

