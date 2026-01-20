package com.docencia.tasks.adapters.out.persistence;

import jakarta.persistence.*;

@Entity
@Table(name = "tasks")
public class TaskJpaEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String title;

  private String description;

  private boolean completed;

  /**
   * Constructor vacio
   */
  public TaskJpaEntity() {

  }

  /**
   * Constructor con todos los parametros
   * 
   * @param id          id de la tarea
   * @param title       titulo de la tarea
   * @param description descripcion de la tarea
   * @param completed   estado de la tarea
   */
  public TaskJpaEntity(Long id, String title, String description, boolean completed) {
    this.id = id;
    this.title = title;
    this.description = description;
    this.completed = completed;
  }

  public Long getId() {
    return id;
  }

  public String getTitle() {
    return title;
  }

  public String getDescription() {
    return description;
  }

  public boolean isCompleted() {
    return completed;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public void setCompleted(boolean completed) {
    this.completed = completed;
  }
}
