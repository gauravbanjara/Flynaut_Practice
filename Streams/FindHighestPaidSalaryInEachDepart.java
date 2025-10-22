package Streams;

import java.util.*;
import java.util.stream.Collectors;

public class FindHighestPaidSalaryInEachDepart {
    public static void main(String[] args) {
        List<Employe> employes = Arrays.asList(
                new Employe("gaurav","IT",25000),
                new Employe("mukesh","IT",75000),
                new Employe("mahi","Cloud",55000),
                new Employe("akash","IT",60000),
                new Employe("vikas","Marketing",35000),
                new Employe("bhagi","Cloud",45000),
                new Employe("yog","Marketing",65000)
        );

        Map<String, Optional<Employe>> result = employes.stream()
                .collect(Collectors.groupingBy(Employe::getDepartment, Collectors
                        .maxBy(Comparator.comparing(Employe::getSalary))));
        System.out.println(result);
    }
}
