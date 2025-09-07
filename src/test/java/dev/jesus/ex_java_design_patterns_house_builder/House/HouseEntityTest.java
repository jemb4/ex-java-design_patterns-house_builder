package dev.jesus.ex_java_design_patterns_house_builder.House;

import static org.hamcrest.Matchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.instanceOf;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class HouseEntityTest {
  private HouseEntity house;

  @BeforeEach
  void setUp() {
    house = HouseEntity.builder()
        .hasFancyStatues(true)
        .hasGarage(true)
        .hasGarden(true)
        .hasSwimmingPool(true)
        .build();
  }

  @Test
  void testHouse_InitializationWithAllParamsTrue() {

    assertThat(house, is(instanceOf(HouseEntity.class)));
    assertThat(house.getClass().getDeclaredFields().length, is(equalTo(4)));
    assertTrue(house.hasSwimmingPool());
  }

  @Test
  void testHouseEntity() {

    house.setHasFancyStatues(false);
    house.setHasGarage(false);
    house.setHasGarden(false);
    house.setHasSwimmingPool(false);

    assertFalse(house.hasFancyStatues());
    assertFalse(house.hasGarage());
    assertFalse(house.hasGarden());
    assertFalse(house.hasSwimmingPool());
  }

}
