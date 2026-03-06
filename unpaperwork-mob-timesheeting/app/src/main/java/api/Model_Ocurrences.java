package api;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class Model_Ocurrences {
    @SerializedName("start_date")
    @Expose
    private String startDate;
    @SerializedName("end_date")
    @Expose
    private String endDate;
    @SerializedName("incidence")
    @Expose
    private String incidence;
    @SerializedName("comment")
    @Expose
    private String comment;
    @SerializedName("document")
    @Expose
    private Object document;

    public Model_Ocurrences(String startDate, String endDate, String incidence, String comment, Object document) {
        this.startDate = startDate;
        this.endDate = endDate;
        this.incidence = incidence;
        this.comment = comment;
        this.document = document;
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

    public String getIncidence() {
        return incidence;
    }

    public void setIncidence(String incidence) {
        this.incidence = incidence;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public Object getDocument() {
        return document;
    }

    public void setDocument(Object document) {
        this.document = document;
    }

}
