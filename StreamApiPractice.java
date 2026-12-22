import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class StreamApiPractice {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(12, 5, 8, 20, 15, 8, 30, 3, 25);

        // nums.stream()
        //     .filter(n -> n > 10)
        //     .forEach(System.out::println);



        // List<Integer> squares = nums.stream()
        //                             .map(n -> n*n)
        //                             .collect(Collectors.toList());
                            
        // System.out.println(squares);



        // nums.stream()
        //     .sorted(Comparator.reverseOrder())
        //     .forEach(System.out::println);



        // List<Integer> ls = nums.stream()
        //                        .distinct()
        //                        .collect(Collectors.toList());

        // System.out.println(ls);

        int sum = nums.stream()
                      .filter(n -> n%2 == 0)
                      .reduce(0,(a,c) -> a + c);

        System.out.println(sum);
    }
}
