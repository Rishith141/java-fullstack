
package Day02_17_11;

import java.util.Arrays;
import java.util.List;

public class SalaryFilterDemo {

    public static void main(String[] args) {

        List<Integer> salaries = Arrays.asList(
                28000, 45000, 52000, 68000, 75000, 35000
        );

        System.out.println("Salaries above 50000:");

        salaries.stream()
                .filter(salary -> salary > 50000)
                .forEach(System.out::println);
    }
}
