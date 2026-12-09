package schueler;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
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
    public void setEntity(ResultSet rs) throws SQLException {
        setId(rs.getInt("id"));
        setName(rs.getString("title"));

        // Fremdschluessel: ResultSet enthaelt nur die IDs, nicht die Objekte
        int proId = rs.getInt("proId");
        if (rs.wasNull()) {
            project = null;
        } else {
            project = new Project(null);
            project.setId(proId);
        }

        int priId = rs.getInt("priId");
        if (rs.wasNull()) {
            priority = null;
        } else {
            priority = new Priority(0, null);
            priority.setId(priId);
        }

        String d = rs.getString("date");
        try {
            date = d == null ? null : new SimpleDateFormat("yyyy-MM-dd").parse(d);
        } catch (ParseException e) {
            throw new SQLException("Ungueltiges Datum: " + d, e);
        }
    }

    @Override
    public void parseJSON(String jason) {

    }

    @Override
    public String toJASON() {
        return "";
    }

}
