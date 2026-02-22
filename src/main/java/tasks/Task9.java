package tasks;

import common.Person;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/*
Далее вы увидите код, который специально написан максимально плохо.
Постарайтесь без ругани привести его в надлежащий вид
P.S. Код в целом рабочий (не везде), комментарии оставлены чтобы вам проще понять чего же хотел автор
P.P.S Здесь ваши правки необходимо прокомментировать (можно в коде, можно в PR на Github)
 */
public class Task9 {

  private long count;

  // Костыль, эластик всегда выдает в топе "фальшивую персону".
  // Конвертируем начиная со второй
  public List<String> getNames(List<Person> persons) {
    // (Vadim) Замена логического выражения на метод класса, для повышения читаемости
    if (persons.isEmpty()) {
      return Collections.emptyList();
    }
    // Заменил удаление объекта на skip
    return persons.stream().skip(1).map(Person::firstName).collect(Collectors.toList());
  }

  // Зачем-то нужны различные имена этих же персон (без учета фальшивой разумеется)
  public Set<String> getDifferentNames(List<Person> persons) {
    // (Vadim) Ненужное использование stream-ов заменил на вызов конструктора с переводом List в HashSet.
    // (Vadim) Строчка стала короче и понятнее.
    return new HashSet<>(getNames(persons));
  }

  // Тут фронтовая логика, делаем за них работу - склеиваем ФИО
  public String convertPersonToString(Person person) {
    // (Vadim) Убрал многострочные if-else с конкатенацией not null строк в одну строку
    // и заменил на stream. Как итог - строчек меньше, код не менее понятный и, насколько я понимаю, чуть быстрее (Idea немного помогла).
    return Stream.of(person.secondName(), person.firstName(), person.middleName())
            .filter(Objects::nonNull)
            .collect(Collectors.joining(" "));
}

  // словарь id персоны -> ее имя
  public Map<Integer, String> getPersonNames(Collection<Person> persons) {
    // (Vadim) Заменил цикл с условием на stream (строчек стало меньше, читаемость не упала)
    return persons.stream()
            .collect(Collectors.toMap(Person::id, Person::firstName));
  }

  // есть ли совпадающие в двух коллекциях персоны?
  public boolean hasSamePersons(Collection<Person> persons1, Collection<Person> persons2) {
    // (Vadim) Исходный алгоритм работал за O(n^2).
    // Использование HashSet и сравнение элементов на основе размеров множеств должно занимать O(n).
    HashSet<Person> set_1 = new HashSet<>(persons1);
    HashSet<Person> set_2 = new HashSet<>(persons2);
    HashSet<Person> all_set = new HashSet<>(persons1); all_set.addAll(persons2);
    return set_1.size() + set_2.size() != all_set.size();
  }

  // Посчитать число четных чисел
  // (Vadim) Поменял сигнатуру т.к. заставлять пользователей метода конвертировать коллекцию в stream не очень (наверное)
  // Убрал лишнюю переменную count и использовал стандартный метод count для stream-ов.
  public long countEven(Collection<Integer> numbers) {
    return numbers.stream().
            filter(num -> num % 2 == 0)
            .count();
  }

  // Загадка - объясните почему assert тут всегда верен
  // Пояснение в чем соль - мы перетасовали числа, обернули в HashSet, а toString() у него вернул их в сортированном порядке
  //(Vadim) Рискну предположить, что при приведении перетасованных чисел к HashSet, они возвращаются к исходному порядку
  // т.к. HashSet содержит в себе HashMap, а для Integer метод hash возвращает число, на которое ссылается Integer.
  // А это значит, что числа займут позиции в массиве HashMap по индексам, равным их значениям.
  void listVsSet() {
    List<Integer> integers = IntStream.rangeClosed(1, 10000).boxed().collect(Collectors.toList());
    List<Integer> snapshot = new ArrayList<>(integers);
    Collections.shuffle(integers);
    Set<Integer> set = new HashSet<>(integers);
    assert snapshot.toString().equals(set.toString());
  }
}
