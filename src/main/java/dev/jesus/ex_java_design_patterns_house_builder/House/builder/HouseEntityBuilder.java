package dev.jesus.ex_java_design_patterns_house_builder.House.builder;

import dev.jesus.ex_java_design_patterns_house_builder.House.HouseEntity;

public class HouseEntityBuilder implements IHouseBuilder {

  private final HouseEntity house;

  public HouseEntityBuilder() {
    this.house = new HouseEntity();
  }

  @Override
  public HouseEntityBuilder hasFancyStatues(boolean hasFancyStatues) {
    house.setHasFancyStatues(true);
    return this;
  }

  @Override
  public HouseEntityBuilder hasGarage(boolean hasGarage) {
    house.setHasGarage(true);
    return this;
  }

  @Override
  public HouseEntityBuilder hasGarden(boolean hasGarden) {
    house.setHasGarden(true);
    return this;
  }

  @Override
  public HouseEntityBuilder hasSwimmingPool(boolean hasSwimmingPool) {
    house.setHasSwimmingPool(true);
    return this;
  }

  @Override
  public HouseEntity build() {
    return this.house;
  }

}
