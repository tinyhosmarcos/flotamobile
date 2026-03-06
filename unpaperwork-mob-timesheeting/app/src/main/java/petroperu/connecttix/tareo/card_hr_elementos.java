package petroperu.connecttix.tareo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class card_hr_elementos implements Serializable {
    String id, party_name, company_party, regime, position, start_date, end_date, regime_conunter;

    public card_hr_elementos(String id, String party_name, String company_party, String regime, String position, String start_date, String end_date, String regime_conunter) {
        this.id = id;
        this.party_name = party_name;
        this.company_party = company_party;
        this.regime = regime;
        this.position = position;
        this.start_date = start_date;
        this.end_date = end_date;
        this.regime_conunter = regime_conunter;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getParty_name() {
        return party_name;
    }

    public void setParty_name(String party_name) {
        this.party_name = party_name;
    }

    public String getCompany_party() {
        return company_party;
    }

    public void setCompany_party(String company_party) {
        this.company_party = company_party;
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

    public String getStart_date() {
        return start_date;
    }

    public void setStart_date(String start_date) {
        this.start_date = start_date;
    }

    public String getEnd_date() {
        return end_date;
    }

    public void setEnd_date(String end_date) {
        this.end_date = end_date;
    }

    public String getRegime_conunter() {
        return regime_conunter;
    }

    public void setRegime_conunter(String regime_conunter) {
        this.regime_conunter = regime_conunter;
    }
}


