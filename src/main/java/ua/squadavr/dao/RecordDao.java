package ua.squadavr.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;
import ua.squadavr.entity.Record;
import ua.squadavr.entity.RecordStatus;

import java.util.List;

@Repository
public class RecordDao {
    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public List<Record> findAllRecords() {
        Query query = entityManager.createQuery("SELECT r FROM Record r ORDER BY r.id ASC");
        List<Record> records = query.getResultList();

        return records;
    }

//    public List<Record> findActiveRecords(){
//        List<Record> result = records.stream()
//                .filter(record -> record.getStatus() == RecordStatus.ACTIVE).toList();
//        return new ArrayList<>(result);
//    }
//    public List<Record> findDoneRecords(){
//        List<Record> result = records.stream()
//                .filter(record -> record.getStatus() == RecordStatus.DONE).toList();
//        return new ArrayList<>(result);
//    }

    @Transactional
    public void saveRecord(Record record) {
        entityManager.persist(record);

    }

    @Transactional
    public void updateRecordStatus(int id, RecordStatus newStatus) {

        Query query = entityManager.createQuery("UPDATE Record SET status = :status WHERE id =:id");
        query.setParameter("id", id);
        query.setParameter("status", newStatus);
        query.executeUpdate();
    }

    @Transactional
    public void deleteRecord(int id) {
        Query query = entityManager.createQuery("DELETE FROM Record WHERE id = :id");
        query.setParameter("id", id);
        query.executeUpdate();
    }
}

/*
public void templateWithTransactions(Record record){
    EntityManager entityManager = entityManagerFactory.createEntityManager();
    try{
        entityManager.getTransaction().begin();

        entityManager.getTransaction().commit();
    } catch (Exception e){
        System.out.println("Exception caught, executing rollback");
        if (entityManager.getTransaction().isActive()) {
            entityManager.getTransaction().rollback();
        }
    } finally {
        entityManager.close();
    }
}
 */