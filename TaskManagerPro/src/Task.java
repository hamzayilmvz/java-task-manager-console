public class Task {
    private int id;
    private String title;
    private TaskStatus status;


    public Task(int id, String title) {
        this.id = id;
        this.title = title;
        this.status=TaskStatus.PENDING;

    }

    public TaskActionResult complete() {
        if(this.status==TaskStatus.CANCELLED) {
            return TaskActionResult.CANNOT_COMPLETE_CANCELLED;
        }
        else if(this.status==TaskStatus.COMPLETED) {
            return TaskActionResult.ALREADY_COMPLETED;
        }
        else  {
            this.status = TaskStatus.COMPLETED;
            return TaskActionResult.SUCCESS;

        }

    }

    public TaskActionResult cancel() {
        if (this.status == TaskStatus.CANCELLED) {
            return TaskActionResult.ALREADY_CANCELLED;
        } else if (this.status == TaskStatus.COMPLETED) {
            return TaskActionResult.CANNOT_CANCEL_COMPLETED;
        } else  {
            this.status = TaskStatus.CANCELLED;
            return TaskActionResult.SUCCESS;
        }



    }



    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "[" + id + "] " + title + " - " + status;
    }
}
