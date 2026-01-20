package com.docencia.tasks.business;

import java.util.List;
import java.util.Optional;

import com.docencia.tasks.domain.model.Task;

public interface ITaskService {
  /**
   * Crea una tarea
   * 
   * @param task tarea que quieres crear
   * @return la tarea creada
   */
  Task create(Task task);

  /**
   * Obtiene todas las tareas
   * 
   * @return Lista con todas las tareas
   */
  List<Task> getAll();

  /**
   * Devuelve la tarea por id
   * 
   * @param id id de la tarea
   * @return La tarea si existe si no null
   */
  Optional<Task> getById(Long id);

  /**
   * Actualiza una tarea
   * 
   * @param id    id de la tarea a actualizar
   * @param patch los cambios a realizar en la tarea
   * @return la tarea ya actualizada
   */
  Optional<Task> update(Long id, Task patch);

  /**
   * Borra una tarea
   * 
   * @param id id de la tarea a borrar
   * @return true si es borrada
   */
  boolean delete(Long id);
}
