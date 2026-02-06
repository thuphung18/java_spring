package DAO;

import java.util.List;

public interface DAOInterface <T>{
    public List<T> getAll();
    public T getById(int id);
    public void Create(T t);
    public void Delete(T t);
    public void Udate(T t);
}
