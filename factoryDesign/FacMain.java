public class FacMain {
    
    public static void main(String[] args) {
        //normal method

        // Employee e = new DevOps();
        // System.out.println( e.salary(1770));
        // Employee e1 = new FrontEnd();
        // System.out.println( e1.salary(1570));
        // Employee e2 = new BackEnd();
        // System.out.println( e2.salary(1870));

        //To implement FactoryDesign Pattern make a factory class //FactoryDesignImp
        Employee employee = FactoryDesignImp.getEmployee("DevOps Enginner");
        System.out.println(employee.salary(2999));
     

    }
}
