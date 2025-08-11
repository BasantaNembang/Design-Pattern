
public class FactoryDesignImp {

    public static Employee getEmployee(String employee) {
        if (employee.trim().equalsIgnoreCase("FrontEnd Developer")) {
            return new FrontEnd();
        } else if (employee.trim().equalsIgnoreCase("BackEnd Developer")) {
            return new BackEnd();
        } else if (employee.trim().equalsIgnoreCase("DevOps Enginner")) {
            return new DevOps();
        } else {
            System.out.println("No found such employee");
            return null;
        }
    }

}
