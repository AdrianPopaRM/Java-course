package teme.w06_collections.ex3_person_registry;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

class PersonsRegistryImpl implements PersonsRegistry {
    private Map<Integer, Person> registeredPersons = new HashMap<>();
    private int numberOfPersons = 0;

    @Override
    public void register(Person p) {
        registeredPersons.putIfAbsent(p.getCnp(), p);
    }

    @Override
    public void unregister(int cnp) {
        if (registeredPersons.containsKey(cnp)) {
            registeredPersons.remove(cnp);
        }
    }

    @Override
    public int count() {
        return registeredPersons.size();
    }

    @Override
    public Set<Integer> cnps() {
        Set<Integer> allPersonsCNP = new HashSet<>();

        if (registeredPersons.size() > 0) {
            for (Integer cnp : registeredPersons.keySet()) {
                allPersonsCNP.add(cnp);
            }
        }

        return allPersonsCNP;
    }

    @Override
    public Set<String> uniqueNames() {
        Set<String> uniquePersonsName = new HashSet<>();

        if (registeredPersons.size() > 0) {
            for (Person person : registeredPersons.values()) {
                uniquePersonsName.add(person.getName());
            }
        }

        return uniquePersonsName;
    }

    @Override
    public Person findByCnp(int cnp) {
        if (registeredPersons.containsKey(cnp)) {
            return registeredPersons.get(cnp);
        }
        return null;
    }

    @Override
    public Set<Person> findByName(String name) {
        Set<Person> namesFound = new HashSet<>();

        for (Person person : registeredPersons.values()) {
            if (person.getName().equalsIgnoreCase(name.toLowerCase())) {
                namesFound.add(person);
            }
        }

        return namesFound;
    }

    @Override
    public double averageAge() {
        if (registeredPersons.size() > 0) {
            double sumAge = 0;
            int counterAge = 0;

            for (Person person : registeredPersons.values()) {
                sumAge += person.getAge();
                counterAge++;
            }
            return sumAge / counterAge;
        }
        return 0;
    }

    @Override
    public double adultsPercentage() {
        if (registeredPersons.size() > 0) {
            double adults = 0;
            for (Person person : registeredPersons.values()) {
                if (person.getAge() >= 18) {
                    adults++;
                }
            }
            return adults / registeredPersons.size() * 100;
        }
        return 0;
    }

    @Override
    public double adultsWhoVotedPercentage() {
        if (registeredPersons.size() > 0) {
            double adults = adultsPercentage() / 100 * registeredPersons.size();
            double adultsWhoVoted = 0;
            for (Person person : registeredPersons.values()) {
                if (person.getHasVoted()) {
                    adultsWhoVoted++;
                }
            }
            return adultsWhoVoted / adults;
        }
        return 0;
    }

}
