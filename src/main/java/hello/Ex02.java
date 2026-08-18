package hello;

import java.util.Optional;

public class Ex02 {
    public static void main(String[] args) {
        // Optional 안에 hello 담아서 꺼내서 출력하기
        Optional<String> strHello = Optional.of("hello");
        System.out.println(strHello.get());

        // Optional 안에 빈값을 담고 값이 없으면 빈값 출력
        Optional<String> empty = Optional.empty();
        System.out.println(empty.orElse("빈 값"));

        System.out.println(Optional.ofNullable(null).orElse("기본값"));
    }
}
