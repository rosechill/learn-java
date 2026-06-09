package pzn.test.repository;

import pzn.test.data.Person;

public interface PersonRepository {

    Person selectById(String id);

    void insert(Person person);
}
