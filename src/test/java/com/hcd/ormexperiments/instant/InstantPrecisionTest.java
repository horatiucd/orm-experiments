package com.hcd.ormexperiments.instant;

import com.asentinel.common.orm.OrmOperations;
import com.asentinel.common.orm.mappers.Column;
import com.asentinel.common.orm.mappers.PkColumn;
import com.asentinel.common.orm.mappers.Table;
import com.asentinel.common.orm.persist.UpdateType;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZonedDateTime;

@SpringBootTest
@Transactional
class InstantPrecisionTest {

    @Autowired
    private OrmOperations orm;

    @Test
    void checkInstantPrecision() {
        Entity entity = new Entity();
        entity.id = 1;
        entity.localDate = LocalDate.now();
        entity.localDateTime = LocalDateTime.now();
        entity.localTime = LocalTime.now();
        entity.zonedDateTime = ZonedDateTime.now();
        entity.instant = Instant.now();
        orm.update(entity, UpdateType.INSERT);

        Entity dbEntity = orm.getEntity(Entity.class, entity.id);
        Assertions.assertNotNull(dbEntity);
        Assertions.assertEquals(entity.localDate, dbEntity.localDate);

        System.out.println("Initial   LocalDate: " + entity.localDate);
        System.out.println("DB Entity LocalDate: " + dbEntity.localDate);
        System.out.println();

        System.out.println("Initial   LocalDateTime: " + entity.localDateTime);
        System.out.println("DB Entity LocalDateTime: " + dbEntity.localDateTime);
        System.out.println();

        System.out.println("Initial   LocalTime: " + entity.localTime);
        System.out.println("DB Entity LocalTime: " + dbEntity.localTime);
        System.out.println();

        System.out.println("Initial   ZonedDateTime: " + entity.zonedDateTime);
        System.out.println("DB Entity ZonedDateTime: " + dbEntity.zonedDateTime);
        System.out.println();

        System.out.println("Initial   Instant: " + entity.instant);
        System.out.println("DB Entity Instant: " + dbEntity.instant);
    }

    @Table("entity")
    private static class Entity {
        @PkColumn("id")
        int id;

        @Column(value = "dateLocalDate")
        LocalDate localDate;

        @Column(value = "dateLocalDateTime")
        LocalDateTime localDateTime;

        @Column(value = "dateLocalTime")
        LocalTime localTime;

        @Column(value = "dateZonedDateTime")
        ZonedDateTime zonedDateTime;

        @Column(value = "dateInstant")
        Instant instant;
    }
}
