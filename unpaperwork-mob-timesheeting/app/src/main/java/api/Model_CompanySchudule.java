package api;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
public class Model_CompanySchudule {
    @SerializedName("pk")
    @Expose
    private Integer pk;
    @SerializedName("party")
    @Expose
    private String party;

    public Integer getPk() { return pk; }
    public void setPk(Integer pk) { this.pk = pk; }

    public String getParty() {
        return party;
    }
    public void setParty(String party) {
        this.party = party;
    }

}
