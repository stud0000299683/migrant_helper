package ru.utmn.chamortsev.migranthelper.repository;

import ru.utmn.chamortsev.migranthelper.model.PersonalData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PersonalDataRepository extends JpaRepository<PersonalData, Long> {
}