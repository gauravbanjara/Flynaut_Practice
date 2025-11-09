package Streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class FindEmployeeBySalary {
    public static void main(String[] args) {
        List<Employe> employes = Arrays.asList(
                new Employe("gaurav","IT",25000),
                new Employe("mukesh","IT",45000),
                new Employe("mahi","Cloud",75000),
                new Employe("akash","Database",60000),
                new Employe("vikas","Marketing",35000),
                new Employe("bhagi","Cloud",55000)
        );

        List<Employe> sortedList = employes.stream()
                .sorted(Comparator.comparing(Employe::getSalary).reversed())
                .collect(Collectors.toList());
        System.out.println(sortedList);

        Optional<Employe> first = employes.stream()
                .sorted(Comparator.comparing(Employe::getSalary).reversed())
                .skip(1)
                .findFirst();
        System.out.println(first);

    }
}
