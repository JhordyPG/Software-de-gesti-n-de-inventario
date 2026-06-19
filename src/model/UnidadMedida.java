package model;


public class UnidadMedida {

    private int IdUnidadMedida;
    private String NombreUnidadMedida;

    public UnidadMedida() {

    }

    public UnidadMedida(int IdUnidadMedida, String NombreUnidadMedida) {
        this.IdUnidadMedida = IdUnidadMedida;
        this.NombreUnidadMedida = NombreUnidadMedida;
    }

    public int getIdUnidadMedida() {
        return IdUnidadMedida;
    }

    public void setIdUnidadMedida(int IdUnidadMedida) {
        this.IdUnidadMedida = IdUnidadMedida;
    }

    public String getNombreUnidadMedida() {
        return NombreUnidadMedida;
    }

    public void setNombreUnidadMedida(String NombreUnidadMedida) {
        this.NombreUnidadMedida = NombreUnidadMedida;
    }
    
    

}
