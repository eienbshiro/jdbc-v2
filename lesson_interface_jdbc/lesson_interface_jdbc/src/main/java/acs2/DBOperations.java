package acs2;
public interface DBOperations {
    public void createEmp(String name, String age, String salary);
    public void updateEmp(int id,String name, String age, String salary);
    public void showEmp(int id);
    public void deleteEmp(int id);
}
