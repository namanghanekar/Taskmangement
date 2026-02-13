package com.example.taskmangement.service;
import com.example.taskmangement.entity.Task;
import com.example.taskmangement.entity.User;
import com.example.taskmangement.repository.TaskRepository;
import com.example.taskmangement.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public Task createTask(Task task, String email) {
        User user = userRepository.findByEmail(email).orElseThrow();
        task.setUser(user);
        return taskRepository.save(task);
    }

    public List<Task> getTasks(String email) {
        User user = userRepository.findByEmail(email).orElseThrow();
        return taskRepository.findByUser(user);
    }

    public Task updateTask(Long id, Task updatedTask) {
        Task task = taskRepository.findById(id).orElseThrow();
        task.setTitle(updatedTask.getTitle());
        task.setDescription(updatedTask.getDescription());
        task.setPriority(updatedTask.getPriority());
        task.setStatus(updatedTask.getStatus());
        task.setDueDate(updatedTask.getDueDate());
        return taskRepository.save(task);
    }

    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }

    public Task patchTask(Long id, Map<String, Object> updates) {

        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        updates.forEach((key, value) -> {

            switch (key) {

                case "title":
                    task.setTitle((String) value);
                    break;

                case "description":
                    task.setDescription((String) value);
                    break;

                case "priority":
                    task.setPriority((String) value);
                    break;

                case "status":
                    task.setStatus((String) value);
                    break;

                case "dueDate":
                    task.setDueDate(java.time.LocalDate.parse((String) value));
                    break;
            }
        });

        return taskRepository.save(task);
    }
}
