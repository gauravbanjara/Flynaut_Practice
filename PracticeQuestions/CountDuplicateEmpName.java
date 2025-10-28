package PracticeQuestions;

import Streams.Employe;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CountDuplicateEmpName {
    public static void main(String[] args) {
        List<Employe> employes = Arrays.asList(
                new Employe("gaurav","IT",25000),
                new Employe("mukesh","IT",45000),
                new Employe("mahi","Cloud",55000),
                new Employe("akash","Database",60000),
                new Employe("vikas","Marketing",35000),
                new Employe("gaurav","Cloud",55000),
                new Employe("yog","Cloud",75000)
        );
        Map<String, Long> map = employes.stream()
                .collect(Collectors.groupingBy(Employe::getName, Collectors.counting()));

        map.entrySet().stream()
                .filter(e->e.getValue()>1)
                .forEach(e-> System.out.println(e.getKey()+ " , "+ e.getValue()));
    }
}
