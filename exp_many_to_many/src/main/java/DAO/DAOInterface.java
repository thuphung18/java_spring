package DAO;

import java.util.List;

public interface DAOInterface <T>{
    public List<T> getAll();
    public T getById(int id);
    public void create(T t);
    public void deleta( T t);
    public void update( T t);
}
