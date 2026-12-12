package backend.springboot.springboot03.model.dto;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name="board")
public class BoardDto {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false, length = 50)
    private String writer;
    @Column(nullable=false, length=100)
    private String title;
    @Column(columnDefinition = "TEXT")
    private String content;
    @Column(updatable = false)
    private LocalDate createdAt;

    public BoardDto() {
    }

    public BoardDto(Long id, String writer, String title, String content, LocalDate createdAt) {
        this.id = id;
        this.writer = writer;
        this.title = title;
        this.content = content;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getWriter() {
        return writer;
    }

    public void setWriter(String writer) {
        this.writer = writer;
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

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDate createdAt) {
        this.createdAt = createdAt;
    }

    @PrePersist
    public void onProPersist() {
        this.createdAt = LocalDate.now();
    }

    @Override
    public String toString() {
        return "BoardDto{" +
                "id=" + id +
                ", writer='" + writer + '\'' +
                ", title='" + title + '\'' +
                ", content='" + content + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }
}
