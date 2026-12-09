package schueler;

import java.sql.ResultSet;
import java.sql.SQLException;

public class Priority extends Entity{

    private int value;

    public Priority(int value,String name) {
        super(name);
        this.setValue(value);
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        if (value<0) value=0;
        this.value = value;
    }

    @Override
    public String getCreateStatement() {
        return String.format("INSERT INTO priority(value, description) VALUES (%d, '%s')",
                getValue(), getName());
    }

    @Override
    public String getUpdateStatement() {
        return String.format("UPDATE priority SET value = %d, description = '%s' WHERE id = %d",
                getValue(), getName(), getId());
    }

    @Override
    public String getDeleteStatement() {
        return String.format("DELETE FROM priority WHERE id = %d", getId());
    }

    @Override
    public String getReadStatement() {
        return String.format("SELECT * FROM priority WHERE id = %d", getId());
    }

    @Override
    public String getReadAllStatement() {
        return "SELECT * FROM priority";
    }

    @Override
    public void setEntity(ResultSet rs) throws SQLException {
        setId(rs.getInt("id"));
        setValue(rs.getInt("value"));
        setName(rs.getString("description"));
    }

    @Override
    public void parseJSON(String jason) {

    }

    @Override
    public String toJASON() {
        return "";
    }
}
