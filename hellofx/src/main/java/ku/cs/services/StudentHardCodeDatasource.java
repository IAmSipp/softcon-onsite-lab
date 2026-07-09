package ku.cs.services;

import ku.cs.models.StudentList;

public class StudentHardCodeDatasource {
    public StudentList readData() {
        StudentList list = new StudentList();

        list.addNewStudent("00000001", "Sipp");
        list.addNewStudent("00000002", "Tar");
        list.addNewStudent("00000003", "Namkhing");
        list.addNewStudent("00000004", "Gunn");
        list.addNewStudent("00000006", "Pond");

        return  list;
    }
}
