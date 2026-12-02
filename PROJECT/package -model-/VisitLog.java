package model;

import java.time.LocalDate;

public class VisitLog {
    private int visitId;
    private int memberId;
    private LocalDate visitDate;

    public VisitLog(int visitId, int memberId, LocalDate visitDate) {
        this.visitId = visitId;
        this.memberId = memberId;
        this.visitDate = visitDate;
    }

    public int getMemberId() {
        return memberId;
    }

    public LocalDate getVisitDate() {
        return visitDate;
    }
}
