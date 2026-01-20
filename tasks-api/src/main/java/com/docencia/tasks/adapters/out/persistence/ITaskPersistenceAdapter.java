package com.docencia.tasks.adapters.out.persistence;

import java.util.List;
import java.util.Optional;

import com.docencia.tasks.domain.model.Task;

public interface ITaskPersistenceAdapter {
  /**
   * Guarda una tarea
   * 
   * @param task tarea a guardar
   * @return la tarea guardada
   */
  Task save(Task task);

  /**
   * Lista todas las tareas
   * 
   * @return List con las tareas
   */
  List<Task> findAll();

  /**
   * Busca una tarea por id
   * 
   * @param id id de la tarea
   * @return La tarea o null
   */
  Optional<Task> findById(Long id);

  /**
   * Borra la tarea por id
   * 
   * @param id id de la tarea
   */
  void deleteById(Long id);

  /**
   * Indica si existe la tarea por id
   * 
   * @param id id de la tarea
   * @return true si existe
   */
  boolean existsById(Long id);
}
