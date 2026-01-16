package com.abayomi.mentormanager.model;

import java.time.LocalDate;

public class SessionModel {
    private int sessionId;
    private int courseId;
    private int mentorId;
    private LocalDate date;

    public SessionModel(int sessionId, int mentorId, int courseId, LocalDate date){
        this.sessionId = sessionId;
        this.mentorId = mentorId;
        this.courseId = courseId;
        this.date = date;
    }

    public int getSessionId(){ return sessionId; }
}
