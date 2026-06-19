package dao;


public interface IDaoExtendido<T> extends IDaoGenerico<T> {

    /**
     *
     * @param texto
     */
    public int obtenerId(String texto);

    /**
     *
     * @param id
     */
    public String obtenerNombre(int id);

}
