package schueler;

import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Project
 */
public class Project extends Entity {

    public Project(String n) {
        super(n);
    }

    @Override
    public String getCreateStatement() {
        return "INSERT INTO project (name) VALUES ('" + getName() + "')";
    }

    @Override
    public String getUpdateStatement() {
        return "UPDATE project SET name = '" + getName() + "' WHERE id = " + getId();
    }

    @Override
    public String getDeleteStatement() {
        return "DELETE FROM project WHERE id = " + getId();
    }

    @Override
    public String getReadStatement() {
        return "SELECT * FROM project WHERE id = " + getId();
    }

    @Override
    public String getReadAllStatement() {
        return "SELECT * FROM project";
    }

    @Override
    public void setEntity(ResultSet rs) throws SQLException {
        setId(rs.getInt("id"));
        setName(rs.getString("name"));
    }

    @Override
    public void parseJSON(String jason) {

    }

    @Override
    public String toJASON() {
        return "";
    }
}
