package org.example;

import org.example.constructor.Adition;
import org.example.constructor.Person;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

      ApplicationContext context =new ClassPathXmlApplicationContext("config.xml");
    Person person=(Person)context.getBean("person");
    Adition adition =(Adition)context.getBean("adition");
    adition.doSum();
    System.out.println(person);
    }
}