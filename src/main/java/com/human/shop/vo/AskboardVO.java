package com.human.shop.vo;

import java.time.LocalDateTime;

public class AskboardVO {
    
    private Integer id;
    private String title;
    private String content;
    private LocalDateTime createdDate;

    // 기본 생성자
    public AskboardVO() {}

    // Getter / Setter 메서드
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }
    
    @Override
    public String toString() {
        return "AskBoardVO [id=" + id + ", title=" + title + ", content=" + content + ", createdDate=" + createdDate + "]";
    }
}
