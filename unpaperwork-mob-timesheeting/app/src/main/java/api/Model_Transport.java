package api;

import com.google.gson.annotations.SerializedName;

import java.util.ArrayList;

public class Model_Transport {
    private int id_sql;
    public int pk;
    @SerializedName("party")
    public String name;
    public ArrayList<Model_OperationSchudule> operation;

    public ArrayList<Model_OperationSchudule> getOperation() {
        return operation;
    }

    public void setOperation(ArrayList<Model_OperationSchudule> operation) {
        this.operation = operation;
    }

    public int getId_sql() {
        return id_sql;
    }

    public void setId_sql(int id_sql) {
        this.id_sql = id_sql;
    }

    public int getPk() {
        return pk;
    }

    public void setPk(int pk) {
        this.pk = pk;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
