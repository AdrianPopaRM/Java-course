package teme.w08_streams.ex4_person_registry;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

class PersonsRegistryWithStreams implements PersonsRegistry {

    private Map<Integer, Person> registeredPersons = new HashMap<>();

    /**
     * Ok not to use streams for this one
     */
    @Override
    public void register(Person p) {
        registeredPersons.putIfAbsent(p.getCnp(), p);
    }

    /**
     * Ok not to use streams for this one
     */
    @Override
    public void unregister(int cnp) {
        registeredPersons.remove(cnp);
    }

    /**
     * Ok not to use streams for this one
     */
    @Override
    public int count() {
        return registeredPersons.size();
    }

    /**
     * Ok not to use streams for this one
     */
    @Override
    public Person findByCnp(int cnp) {
        return registeredPersons.get(cnp);
    }

    /**
     * Ok not to use streams for this one
     */
    @Override
    public Set<Integer> cnps() {
        return registeredPersons.keySet();
    }

    //--- These should be done using streams operations! ---//

    @Override
    public Set<String> uniqueNames() {
        Collection<Person> people = registeredPersons.values();
        return people.stream()
                .map(p -> p.getName())
                .collect(Collectors.toSet());
    }

    @Override
    public Set<Person> findByName(String name) {
        return registeredPersons.values()
                .stream()
                .filter(p -> p.getName().equalsIgnoreCase(name))
                .collect(Collectors.toSet());
    }

    @Override
    public double averageAge() {
        return registeredPersons.values()
                .stream()
                .mapToInt(p -> p.getAge())
                .average()
                .orElse(0);
    }

    @Override
    public double adultsPercentage() {
        double numberOfAdults = registeredPersons.values()
                .stream()
                .filter(p -> p.getAge() >= 18)
                .count();
        return numberOfAdults > 0 ? numberOfAdults / registeredPersons.size() * 100 : 0;
    }

    @Override
    public double adultsWhoVotedPercentage() {
        double numberOfAdultsWhoVoted = registeredPersons.values()
                .stream()
                .filter(p -> p.getAge() >= 18 && p.isHasVoted())
                .count();
        return numberOfAdultsWhoVoted > 0 ?
                numberOfAdultsWhoVoted / (adultsPercentage() * registeredPersons.size() / 100) * 100 : 0;
    }


    /**
     * Some manual tests
     */
    public static void main(String[] args) {
        PersonsRegistryWithStreams reg = new PersonsRegistryWithStreams();
        reg.register(new Person(1234, "Ion", 14, false));
        reg.register(new Person(2233, "Ana", 12, false));
        reg.register(new Person(2678, "Ana", 3, false));
        reg.register(new Person(1235, "Costel", 21, false));
        reg.register(new Person(2367, "Maria", 33, true));

        System.out.println("Registered persons count: " + reg.count());
        System.out.println("Average age: " + reg.averageAge());
        System.out.println("Adults percentage: " + reg.adultsPercentage());
        System.out.println("Voters percentage (vs all adults): " + reg.adultsWhoVotedPercentage());

        System.out.println("Unique names: " + reg.uniqueNames());
        System.out.println("Persons named 'ana': " + reg.findByName("ana"));
        System.out.println("Person with cnp 2678: " + reg.findByCnp(2678));
        System.out.println("Person with cnp 1000: " + reg.findByCnp(1000));

        reg.unregister(2678);
        System.out.println("Registered persons count: " + reg.count());
        System.out.println("Person with cnp 2678: " + reg.findByCnp(2678));
    }
}
