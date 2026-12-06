public class Assignment {

    private String title;
    private String course;
    private String dueDate;
    private String priority;
    private String status;

    public Assignment(String title, String course, String dueDate,
                      String priority, String status) {
        this.title = title;
        this.course = course;
        this.dueDate = dueDate;
        this.priority = priority;
        this.status = status;
    }

    public String getTitle() {
        return title;
    }

    public String getCourse() {
        return course;
    }

    public String getDueDate() {
        return dueDate;
    }

    public String getPriority() {
        return priority;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
