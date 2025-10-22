package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FindDepartHavingEmpMoreThan {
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

        Map<String, Long> map = employes.stream()
                .collect(Collectors.groupingBy(Employe::getDepartment, Collectors.counting()));

        List<Map.Entry<String, Long>> result = map.entrySet().stream()
                .filter(e -> e.getValue() >= 3)
                .toList();

        System.out.println(result);
    }
}
