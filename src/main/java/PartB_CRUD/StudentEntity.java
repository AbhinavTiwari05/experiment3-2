package PartB_CRUD;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class StudentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String name;
    private String course;

    public StudentEntity() {}
    public StudentEntity(String name, String course) {
        this.name = name;
        this.course = course;
    }

    public Integer getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }

    @Override
    public String toString() {
        return "StudentEntity{id=" + id + ", name='" + name + "', course='" + course + "'}";
    }
}
