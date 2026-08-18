package hello;

import java.util.Optional;

public class Main {

    public static Optional<String> getName() {
        return Optional.of("홍길동");
    }

    public static void main(String[] args) {
        System.out.println("안녕하세요 김연호입니다.");
        String name = null;
        if (name != null) {
            System.out.println("name.length() " + name.length());
        }
        Optional<String> optional = getName();
        optional.ifPresent(s -> System.out.println(s));
    }
}