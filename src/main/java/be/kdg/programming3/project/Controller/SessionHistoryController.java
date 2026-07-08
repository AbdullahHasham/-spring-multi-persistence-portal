package be.kdg.programming3.project.Controller;


import be.kdg.programming3.project.Domain.PageVisit;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/sessionHistory")
public class SessionHistoryController {

    @GetMapping
    public String sessionHistory(HttpSession session, Model model) {
        List<PageVisit> history = (List<PageVisit>) session.getAttribute("sessionHistory");
        if (history == null) {
            history = new ArrayList<>();
        }
        model.addAttribute("history", history);
        return "sessionHistory";
    }

    public static void trackPageVisit(HttpSession session, String pageName) {
        List<PageVisit> history = (List<PageVisit>) session.getAttribute("sessionHistory");
        if (history == null) {
            history = new ArrayList<>();
        }
        history.add(new PageVisit(pageName, LocalDateTime.now()));
        session.setAttribute("sessionHistory", history);
    }
}
