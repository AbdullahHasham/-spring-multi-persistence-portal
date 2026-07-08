package be.kdg.programming3.project.Domain;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class PageVisit {
    private String pageName;
    private LocalDateTime timeStamp;
    private String formattedTimeStamp;

    public PageVisit(String pageName, LocalDateTime timeStamp) {
        this.pageName = pageName;
        this.timeStamp = timeStamp;
        setFormattedTimeStamp();
    }

    public String getPageName() {
        return pageName;
    }

    public void setPageName(String pageName) {
        this.pageName = pageName;
    }

    public LocalDateTime getTimeStamp() {
        return timeStamp;
    }

    public void setTimeStamp(LocalDateTime timeStamp) {
        this.timeStamp = timeStamp;
    }
    public void setFormattedTimeStamp() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        formattedTimeStamp = timeStamp.format(formatter);
    }

    public String getFormattedTimeStamp() {
        return formattedTimeStamp;
    }


}
