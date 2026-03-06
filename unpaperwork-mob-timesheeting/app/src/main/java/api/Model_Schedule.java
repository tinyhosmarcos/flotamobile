package api;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class Model_Schedule {
    @SerializedName("id")
    @Expose
    private Integer id;
    @SerializedName("party")
    @Expose
    private Model_Party party;
    @SerializedName("company")
    @Expose
    private Model_CompanySchudule company;
    @SerializedName("operation")
    @Expose
    private Model_OperationSchudule operation;
    @SerializedName("regime")
    @Expose
    private String regime;
    @SerializedName("position")
    @Expose
    private String position;
    @SerializedName("start_date")
    @Expose
    private String startDate;
    @SerializedName("end_date")
    @Expose
    private String endDate;
    @SerializedName("regime_counter")
    @Expose
    private Integer regimeCounter;

    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }

    public Model_Party getModel_Party() {
        return party;
    }
    public void setModel_Party(Model_Party party) {
        this.party = party;
    }

    public Model_CompanySchudule getModel_Company() {
        return company;
    }
    public void setModel_Company(Model_CompanySchudule company) {
        this.company = company;
    }

    public Model_OperationSchudule getModel_Operation() {
        return operation;
    }
    public void setModel_Operation(Model_OperationSchudule operation) {
        this.operation = operation;
    }

    public String getRegime() {
        return regime;
    }
    public void setRegime(String regime) {
        this.regime = regime;
    }

    public String getPosition() {
        return position;
    }
    public void setPosition(String position) {
        this.position = position;
    }

    public String getStartDate() {
        return startDate;
    }
    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }
    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public Integer getRegimeCounter() {
        return regimeCounter;
    }
    public void setRegimeCounter(Integer regimeCounter) {
        this.regimeCounter = regimeCounter;
    }

}
