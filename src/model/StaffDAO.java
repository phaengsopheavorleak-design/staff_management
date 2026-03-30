package model;

import java.util.List;

public interface StaffDAO {
    void insert(StaffMember s);
    List<StaffMember> getAll();
    StaffMember getById(int id);
    void update(StaffMember s);
    void delete(int id);
    int nextId();
}