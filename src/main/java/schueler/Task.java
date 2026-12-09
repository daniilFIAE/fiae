package schueler;

import java.sql.ResultSet;
import java.util.Date;

public class Task extends Entity {

    private Priority priority;
    private Project project;
    private Date date;

    public Task(String title, Date d) {
        super(title);
        date = d;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getTitle() {
        return super.getName();
    }

    public void setProject(Project project) {
        this.project = project;
    }

    public Project getProject() {
        return project;
    }

    public Priority getPriority() {
        return priority;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    @Override
    public String getCreateStatement() {
        return "insert into task (title, proId, priId, date) values ('"
            + getTitle() + "', "
            + (project == null ? "null" : project.getId()) + ", "
            + (priority == null ? "null" : priority.getId()) + ", '"
            + new java.text.SimpleDateFormat("yyyy-MM-dd").format(date) + "');";
    }

    @Override
    public String getUpdateStatement() {
        // TODO Auto-generated method stub
        return "update task set title='" + getTitle() + "' where id=" + getId() + ";";
    }

    @Override
    public String getDeleteStatement() {
        // TODO Auto-generated method stub
        return "delete from task where id='" + getId() + "';";
    }

    @Override
    public String getReadStatement() {
        // TODO Auto-generated method stub
        return "select * from task where id='" + getId() + "';";
    }

    @Override
    public String getReadAllStatement() {
        return "select * from task";
    }

    @Override
    public void setEntity(ResultSet rs) {

    }

    @Override
    public void parseJSON(String jason) {

    }

    @Override
    public String toJASON() {
        return "";
    }

}
