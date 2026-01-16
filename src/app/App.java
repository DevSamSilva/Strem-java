package app;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class App {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(3, 4, 5, 10, 7);

        // Mostra todos os dados
        Stream<Integer> st1 = list.stream();
        System.out.println(Arrays.toString(st1.toArray()));

        // Mostra todos os dados
        Stream<String> st2 = Stream.of("Samuel", "Bob", "Toto");
        System.out.println(Arrays.toString(st2.toArray()));

        // soma de 2 em 2 ate o limite 10
        Stream<Integer> st3 = Stream.iterate(0, x -> x + 2);
        System.out.println(Arrays.toString(st3.limit(10).toArray()));

        // Sistema fimbonate
        Stream<Long> st4 = Stream.iterate(new Long[] { 0L, 1L }, p -> new Long[] { p[1], p[0] + p[1] }).map(p -> p[0]);
        System.out.println(Arrays.toString(st4.limit(10).toArray()));

        List<Integer> list2 = Arrays.asList(3, 4, 5, 10, 7);
        // Operação intermediaria
        Stream<Integer> st5 = list2.stream().map(x -> x * 10);
        // operação terminal(toArray())
        System.out.println(Arrays.toString(st5.toArray()));

        // soma todos os elementos da lista
        int soma = list2.stream().reduce(0, (x, y) -> x + y);
        System.out.println("Soma: " + soma);

        // filtra somente numeros pares e mulktiplica por 10
        List<Integer> newList = list2.stream()
                .filter(x -> x % 2 == 0)
                .map(x -> x * 10)
                .collect(Collectors.toList());
        System.out.println(Arrays.toString(newList.toArray()));

    }
}
