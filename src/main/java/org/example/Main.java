package org.example;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        List<String> words = Arrays.asList("apple", "banana", "cherry", "date", "fig", "grape");
        List<Integer> nums = Arrays.asList(1, 2, 2, 3, 4, 4, 5);
        List<Integer> moreNumbers = Arrays.asList(11, 12, 13);
        List<Person> people = Arrays.asList(
                new Person("Alice", 25),
                new Person("Bob", 17),
                new Person("Charlie", 30),
                new Person("David", 20),
                new Person("Eve", 16)
        );
        List<String> letters = Arrays.asList("a", "b", "a", "c", "b");
        List<String> mixed = Arrays.asList("a", null, "b", null, "c");

        System.out.println("1.Вывести все четные числа из списка numbers.");
        List<Integer> evenNumbers = numbers.stream()
                .filter(n -> n % 2 == 0)
                .toList();
        System.out.println(evenNumbers);

        System.out.println("2.Увеличить каждое число в списке numbers на 1 и вывести.");
        List<Integer> increaseNumbers = numbers.stream()
                .map(n -> n + 1)
                .toList();
        System.out.println(increaseNumbers);

        System.out.println("3.Найти первое число больше 5 в numbers.");
        int firstNumberGreaterThanFive = numbers.stream()
                .filter(n -> n > 5)
                .findFirst()
                .orElseThrow();
        System.out.println(firstNumberGreaterThanFive);

        System.out.println("4.Проверить, есть ли в numbers число 10.");
        boolean containsTen = numbers.contains(10);
        System.out.println("есть ли в numbers число 10: " + containsTen);

        System.out.println("5.Посчитать количество строк в words, длиннее 4 символов.");
        long countLine = words.stream()
                .filter(word -> word.length() > 4)
                .count();
        System.out.println(countLine);

        System.out.println("6.Отсортировать words по длине строки.");
        List<String> sortedWords = words.stream()
                .sorted(Comparator.comparingInt(String::length))
                .toList();
        System.out.println("Слова, отсортированные по длине: " + sortedWords);

        System.out.println("7.Объединить все строки из words в одну через запятую.");
        String joinLine = String.join(",", words);
        System.out.println(joinLine);

        System.out.println("8.Найти максимальное число в numbers.");
        int maxNumber = Collections.max(numbers);
        System.out.println("максимальное число в numbers " + maxNumber);

        System.out.println("9.Найти минимальное число в numbers.");
        int minNumber = Collections.min(numbers);
        System.out.println("минимальное число в numbers " + minNumber);

        System.out.println("10.Найти сумму всех чисел в numbers.");
        int sumNumber = numbers.stream().mapToInt(Integer::intValue).sum();
        System.out.println("сумму всех чисел в numbers " + sumNumber);

        System.out.println("11.Удалить дубликаты в nums.");
        List<Integer> dictinctNums = nums.stream()
                .distinct()
                .toList();
        System.out.println("лист без дубликатов: " + dictinctNums);

        System.out.println("12.Проверить, что все числа в numbers положительные.");
        boolean positiveNum = numbers.stream()
                .allMatch(number -> number > 0);
        System.out.println(positiveNum);

        System.out.println("13.Преобразовать все строки в words в верхний регистр.");
        List<String> uppercase = words.stream()
                .map(String::toUpperCase)
                .toList();
        System.out.println(uppercase);

        System.out.println("14.Вывести строки из words, длина которых равна 5.");
        List<String> linesLengthFive = words.stream()
                .filter(word -> word.length() == 5)
                .toList();
        System.out.println(linesLengthFive);

        System.out.println("15.Найти любое число из numbers, которое больше 7.");
        Optional<Integer> numberMoreSeven = numbers.stream()
                .filter(number -> number > 7)
                .findAny();
        System.out.println(numberMoreSeven);

        System.out.println("16.Вывести первые 3 элемента numbers.");
        List<Integer> firstThreeNumber = numbers.stream()
                .limit(3)
                .toList();
        System.out.println(firstThreeNumber);

        System.out.println("17.Пропустить первые 5 элементов numbers и вывести остальные.");
        List<Integer> restElement = numbers.stream()
                .skip(5)
                .toList();
        System.out.println(restElement);

        System.out.println("18.Объединить numbers и List<Integer> moreNumbers = Arrays.asList(11, 12, 13) в один поток.");
        List<Integer> combinedStream = Stream.concat(numbers.stream(), moreNumbers.stream())
                .toList();
        System.out.println(combinedStream);

        System.out.println("19.Вывести имена людей из people, которым больше 18 лет.");
        List<String> peopleOverEighteen = people.stream()
                .filter(person -> person.getAge() > 18)
                .map(Person::getName)
                .toList();
        System.out.println(peopleOverEighteen);

        System.out.println("20.Отсортировать people по возрасту.");
        List<Person> sortPeopleByAge = people.stream()
                .sorted(Comparator.comparing(Person::getAge))
                .toList();
        System.out.println(sortPeopleByAge);

        System.out.println("21.Сгруппировать people по возрасту (старше 18 и младше).");
        Map<String, List<Person>> groupingPeopleByAge = people.stream()
                .collect(Collectors.groupingBy(person -> person.getAge() < 18 ? "младше 18"
                        : "старше 18"));
        System.out.println(groupingPeopleByAge);

        System.out.println("22.Преобразовать numbers в массив.");
        Integer[] integerArray = numbers.toArray(Integer[]::new);
        System.out.println(Arrays.toString(integerArray));

        System.out.println("23.Дан список List<String> letters = Arrays.asList(\"a\", \"b\", \"a\", \"c\", \"b\");. Вывести уникальные символы.");
        List<String> uniqueSymbols = letters.stream()
                .distinct()
                .toList();
        System.out.println(uniqueSymbols);

        System.out.println("24.Найти среднюю длину строк в words.");
        double averageLineLength = words.stream()
                .mapToInt(String::length)
                .average()
                .orElse(0.0);
        System.out.println(averageLineLength);

        System.out.println("25.Разделить слово \"hello\" на символы и вывести.");
        String hello = "hello";
        for (int i = 0; i < hello.length(); i++) {
            System.out.println(hello.charAt(i));
        }

        System.out.println("26.Дан список List<String> mixed = Arrays.asList(\"a\", null, \"b\", null, \"c\");. Удалить null.");
        List<String> mixedNotNull = mixed.stream()
                .filter(Objects::nonNull)
                .toList();
        System.out.println(mixedNotNull);

        System.out.println("27.Найти самое длинное слово в words.");
        String longWord = words.stream()
                .max(Comparator.comparing(String::length))
                .orElse(null);
        System.out.println(longWord);

        System.out.println("28.Возвести каждое число из numbers в квадрат.");
        List<Integer> squareNumbers = numbers.stream()
                .map(n -> n * n)
                .toList();
        System.out.println(squareNumbers);

        System.out.println("29.Преобразовать numbers в строку вида \"1,2,3,4,5\".");
        String convertNumbers = numbers.subList(0, 5).stream()
                .map(String::valueOf)
                .collect(Collectors.joining(","));
        System.out.println(convertNumbers);

        System.out.println("30.Найти самого старшего человека в people.");
        String seniorMan = String.valueOf(people.stream()
                .max(Comparator.comparing(Person::getAge))
                .orElse(null));
        System.out.println(seniorMan);

    }

}
