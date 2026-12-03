package com.springsecuritycourse.mysecurityapp.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDate;

@Entity
@Table(name = "notice")
public class Notice {

    @Id
    @Column(name = "notice_id")
    private Long noticeId;

    @Column(name = "notice_summary")
    private String noticeSummary;

    @Column(name = "notice_details")
    private String noticeDetails;

    @Column(name = "notic_beg_dt")
    private LocalDate noticBegDt;

    @Column(name = "notic_end_dt")
    private LocalDate noticEndDt;

    @JsonIgnore
    @Column(name = "create_dt")
    private LocalDate createDt;

    @JsonIgnore
    @Column(name = "update_dt")
    private LocalDate updateDt;

    public Notice(){}

    public Notice(String noticeSummary, String noticeDetails, LocalDate noticBegDt, LocalDate noticEndDt, LocalDate createDt, LocalDate updateDt) {
        this.noticeSummary = noticeSummary;
        this.noticeDetails = noticeDetails;
        this.noticBegDt = noticBegDt;
        this.noticEndDt = noticEndDt;
        this.createDt = createDt;
        this.updateDt = updateDt;
    }

    @Override
    public String toString() {
        return "Notice{" +
                "noticeId=" + noticeId +
                ", noticeSummary='" + noticeSummary + '\'' +
                ", noticeDetails='" + noticeDetails + '\'' +
                ", noticBegDt=" + noticBegDt +
                ", noticEndDt=" + noticEndDt +
                ", createDt=" + createDt +
                ", updateDt=" + updateDt +
                '}';
    }

    public Long getNoticeId() {
        return noticeId;
    }

    public void setNoticeId(Long noticeId) {
        this.noticeId = noticeId;
    }

    public String getNoticeSummary() {
        return noticeSummary;
    }

    public void setNoticeSummary(String noticeSummary) {
        this.noticeSummary = noticeSummary;
    }

    public String getNoticeDetails() {
        return noticeDetails;
    }

    public void setNoticeDetails(String noticeDetails) {
        this.noticeDetails = noticeDetails;
    }

    public LocalDate getNoticBegDt() {
        return noticBegDt;
    }

    public void setNoticBegDt(LocalDate noticBegDt) {
        this.noticBegDt = noticBegDt;
    }

    public LocalDate getNoticEndDt() {
        return noticEndDt;
    }

    public void setNoticEndDt(LocalDate noticEndDt) {
        this.noticEndDt = noticEndDt;
    }

    public LocalDate getCreateDt() {
        return createDt;
    }

    public void setCreateDt(LocalDate createDt) {
        this.createDt = createDt;
    }

    public LocalDate getUpdateDt() {
        return updateDt;
    }

    public void setUpdateDt(LocalDate updateDt) {
        this.updateDt = updateDt;
    }
}
