package com.example.todoapp.ui;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eJ\u000e\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\bJ\u0018\u0010\u0012\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0013\u001a\u00020\u0014H\u0086@\u00a2\u0006\u0002\u0010\u0015J\u000e\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\bJ\u000e\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\bR\u001d\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2 = {"Lcom/example/todoapp/ui/TaskViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/example/todoapp/data/TaskRepository;", "(Lcom/example/todoapp/data/TaskRepository;)V", "allTasks", "Landroidx/lifecycle/LiveData;", "", "Lcom/example/todoapp/data/Task;", "getAllTasks", "()Landroidx/lifecycle/LiveData;", "addTask", "", "title", "", "description", "deleteTask", "task", "getTaskById", "id", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toggleCompleted", "updateTask", "app_debug"})
public final class TaskViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.example.todoapp.data.TaskRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.example.todoapp.data.Task>> allTasks = null;
    
    public TaskViewModel(@org.jetbrains.annotations.NotNull()
    com.example.todoapp.data.TaskRepository repository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.example.todoapp.data.Task>> getAllTasks() {
        return null;
    }
    
    public final void addTask(@org.jetbrains.annotations.NotNull()
    java.lang.String title, @org.jetbrains.annotations.NotNull()
    java.lang.String description) {
    }
    
    public final void updateTask(@org.jetbrains.annotations.NotNull()
    com.example.todoapp.data.Task task) {
    }
    
    public final void toggleCompleted(@org.jetbrains.annotations.NotNull()
    com.example.todoapp.data.Task task) {
    }
    
    public final void deleteTask(@org.jetbrains.annotations.NotNull()
    com.example.todoapp.data.Task task) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getTaskById(int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.todoapp.data.Task> $completion) {
        return null;
    }
}