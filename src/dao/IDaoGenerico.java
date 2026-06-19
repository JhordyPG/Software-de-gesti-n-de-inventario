package dao;

import java.util.List;


public interface IDaoGenerico<T> {

    /**
     *
     * @param obj
     */
    public boolean agregar(T obj);

    /**
     *
     * @param obj
     */
    public boolean actualizar(T obj);

    /**
     *
     * @param obj
     */
    public boolean eliminar(T obj);

    public List<T> listar();

    /**
     *
     * @param obj
     */
    public List<T> listar(T obj);

}
