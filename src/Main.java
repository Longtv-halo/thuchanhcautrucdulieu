import data.Employee;
import data.Student;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InterruptedException {
//        String[] actionStructure = { "Java is fun and fast",
//        "concurrent hashmap is thread safe",
//            "java concurrency is powerful"};
//
//        Thread [] threads = new Thread[actionStructure.length];
//
//        Map<String, Integer> freq = new ConcurrentHashMap<>();
//
//        for (int i = 0; i < actionStructure.length; i++) {
//            final String text = actionStructure[i];
//            threads[i] = new Thread(() -> {
//                for (String word : text.split("\\s+")) {
//                    freq.merge(word, 1, Integer::sum);
//                }
//            });
//            threads[i].start();
//        }
//
//        freq.forEach((k,v) -> System.out.println(k + ":" + v));

        System.out.printf("Run main");
        Student student = new Student();
        student.setScore(1);
        student.setId(1);
        student.setFullName("Long");
        student.showData();

        Employee employee = new Employee();
        employee.setId(2);
        employee.setSalary(7000);
        employee.setCompanyName("OneEmpower");
        employee.setFullName("Ga Con");
        employee.showData();
    }
}