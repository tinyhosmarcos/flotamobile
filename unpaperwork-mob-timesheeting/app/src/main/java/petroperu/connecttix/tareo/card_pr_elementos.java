package petroperu.connecttix.tareo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class card_pr_elementos implements Serializable {
    String nombre, empresa, puesto, regimen;

    public card_pr_elementos(String nombre, String empresa, String puesto, String regimen) {
        this.nombre = nombre;
        this.empresa = empresa;
        this.puesto = puesto;
        this.regimen = regimen;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }

    public String getPuesto() {
        return puesto;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    public String getRegimen() {
        return regimen;
    }

    public void setRegimen(String regimen) {
        this.regimen = regimen;
    }

}


