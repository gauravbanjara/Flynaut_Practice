package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class AvgSalaryOfEmpOfEachDepart {
    public static void main(String[] args) {
        List<Employe> employes = Arrays.asList(
                new Employe("gaurav","IT",25000),
                new Employe("mukesh","IT",45000),
                new Employe("mahi","Cloud",55000),
                new Employe("akash","Database",60000),
                new Employe("vikas","Marketing",35000),
                new Employe("bhagi","Cloud",55000),
                new Employe("yog","Cloud",75000)
        );

        Map<String, Double> map = employes.stream()
//                .collect(Collectors.groupingBy(Employe::getDepartment));
                .collect(Collectors.groupingBy(Employe::getDepartment, Collectors.averagingDouble(Employe::getSalary)));

        System.out.println(map);
    }
}
