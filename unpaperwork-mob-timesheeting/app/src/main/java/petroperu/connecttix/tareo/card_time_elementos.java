package petroperu.connecttix.tareo;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class card_time_elementos {
    String date, incidence;

    public card_time_elementos(String date, String incidence) {
        this.date = date;
        this.incidence = incidence;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getIncidence() {
        return incidence;
    }

    public void setIncidence(String incidence) {
        this.incidence = incidence;
    }
}
