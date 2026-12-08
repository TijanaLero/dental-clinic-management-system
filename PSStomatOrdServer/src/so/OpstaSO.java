/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so;

import db.DBBroker;
import db.DBRepository;

/**
 *
 * @author Lero
 */
public abstract class OpstaSO<T> {
    
    protected final DBRepository dbr;

    public OpstaSO() {
        this.dbr = new DBBroker();
    }
    
    public T execute(Object param) throws Exception{
        try{
        precondition(param);
        startTransaction();
        T result = executeOperation(param);
        commitTransaction();
        System.out.println("Uspjesno izvrsena operacija!!!");
        return result;
        } catch(Exception ex){
            System.out.println("Operacija nije uspjesno izvrsena");
            rollbackTransaction();
            throw ex;
        }
    }

    protected abstract void precondition(Object param) throws Exception;

    private void startTransaction() throws Exception {
            
            dbr.connect();
    }

   protected abstract T executeOperation(Object param) throws Exception;

   protected void commitTransaction() throws Exception {
        dbr.commit();
    }

    protected void rollbackTransaction() throws Exception{
        dbr.rollback();
    }
    

    
    
    
}
