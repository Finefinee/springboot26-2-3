package hello;

import java.util.Optional;

public class Ex03 {
    public static void main(String[] args) {
        System.out.println(Optional.ofNullable(getExamScore("수학")).orElse(0));
    }

    private static int getExamScore(String subject) {
        if (subject.equals("수학")) {
            return 100;
        }
        return 90;
    }
}
