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
        return "insert into priority (value, description) values (" + value + ", '" + getName().replace("'", "''") + "');";
    }

    @Override
    public String getUpdateStatement() {
        return "update priority set value=" + value + ", description='" + getName().replace("'", "''") + "' where id=" + getId() + ";";
    }

    @Override
    public String getDeleteStatement() {
        return "delete from priority where id=" + getId() + ";";
    }

    @Override
    public String getReadStatement() {
        return "select * from priority where id=" + getId() + ";";
    }

    @Override
    public String getReadAllStatement() {
        return "select * from priority;";
    }

    @Override
    public void setEntity(ResultSet rs) throws SQLException {
        setId(rs.getInt("id"));
        setValue(rs.getInt("value"));
        setName(rs.getString("description"));
    }
}
