package com.example.test1;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class Controller {

    @Autowired
    SessionFactory sessionfactory;

    @PostMapping("add")
    public String add() {

        Session session = sessionfactory.openSession();
      testlisting t1= new testlisting(1,"java dev",35000,"swapnil");
        testlisting t2= new testlisting(2,"python dev",32000,"Ranjit");
        testlisting t3=new testlisting(3,"aws dev",40000,"Raj");
        testlisting t4=new testlisting(4,"Manager",70000,"john");
        session.save(t1);
        session.save(t2);
        session.save(t3);
        session.save(t4);
        session.beginTransaction().commit();
        session.close();
        return "Successfully entered data";



    }
    @GetMapping("getData")
    public testlisting getdata(){
        Session session=  sessionfactory.openSession();
        testlisting testlisting=session.find(testlisting.class,1);
        return testlisting;
    }
    @GetMapping("postData1")
    public testlisting postdata1() {
        Session session = sessionfactory.openSession();
        testlisting testlistingobj = session.find(testlisting.class, 2);
        System.out.println(testlistingobj);
        session.close();  // always close the session
        return testlistingobj;
    }


}
