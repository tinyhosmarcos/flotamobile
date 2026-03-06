package api;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class Model_Company {
    @SerializedName("pk")
    @Expose
    private Integer pk;
    @SerializedName("party")
    @Expose
    private String party;
    @SerializedName("operation")
    @Expose
    private List<Model_OperationSchudule> operation = null;

    public Integer getPk() {
        return pk;
    }

    public void setPk(Integer pk) {
        this.pk = pk;
    }

    public String getParty() {
        return party;
    }

    public void setParty(String party) {
        this.party = party;
    }

    public List<Model_OperationSchudule> getOperation() {
        return operation;
    }

    public void setOperation(List<Model_OperationSchudule> operation) {
        this.operation = operation;
    }

}
