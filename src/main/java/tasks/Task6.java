package tasks;

import common.Area;
import common.Person;
import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/*
Имеются
- коллекция персон Collection<Person>
- словарь Map<Integer, Set<Integer>>, сопоставляющий каждой персоне множество id регионов
- коллекция всех регионов Collection<Area>
На выходе хочется получить множество строк вида "Имя - регион". Если у персон регионов несколько, таких строк так же будет несколько
 */
public class Task6 {

  public static Set<String> getPersonDescriptions(Collection<Person> persons,
                                                  Map<Integer, Set<Integer>> personAreaIds,
                                                  Collection<Area> areas) {
    Set<String> result = new HashSet<String>();
    for(Person person : persons){
      int unprocc_areas = personAreaIds.get(person.id()).size();
      var area = areas.iterator();
      while (unprocc_areas != 0){
        Area curr_area = area.next();
        if(personAreaIds.get(person.id()).contains(curr_area.getId())){
          unprocc_areas--;
          result.add(person.firstName() + " - " + curr_area.getName());
        }
      }
    }
    return result;
  }
}
