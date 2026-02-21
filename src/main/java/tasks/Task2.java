package tasks;

import common.Person;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

import static java.lang.Math.signum;

/*
Задача 2
На вход принимаются две коллекции объектов Person и величина limit
Необходимо объеденить обе коллекции
отсортировать персоны по дате создания и выдать первые limit штук.
 */
public class Task2 {

  public static List<Person> combineAndSortWithLimit(Collection<Person> persons1,
                                                     Collection<Person> persons2,
                                                     int limit) {

    return Stream.concat(persons1.stream(), persons2.stream())
            .sorted(new PersonComparator())
            .limit(limit)
            .toList();
  }

  public static class PersonComparator implements Comparator<Person>{
    @Override
    public int compare(Person o1, Person o2) {
      return o1.createdAt().compareTo(o2.createdAt());
    }
  }
}
