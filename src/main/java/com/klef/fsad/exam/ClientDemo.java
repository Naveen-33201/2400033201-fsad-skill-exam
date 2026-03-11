
package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        // INSERT RECORD 1
        Inventory inv1 = new Inventory(
                "Laptop",
                "Dell Laptop",
                new Date(),
                "Available",
                60000,
                5
        );
        session.save(inv1);

        // INSERT RECORD 2
        Inventory inv2 = new Inventory(
                "Mouse",
                "Wireless Mouse",
                new Date(),
                "Available",
                800,
                20
        );
        session.save(inv2);

        // DELETE RECORD BASED ON ID
        Inventory inv = session.get(Inventory.class, 1);

        if(inv != null)
        {
            session.delete(inv);
            System.out.println("Record Deleted Successfully");
        }
        else
        {
            System.out.println("Record Not Found");
        }

        tx.commit();
        session.close();

        System.out.println("Operations Completed Successfully");
    }
}
