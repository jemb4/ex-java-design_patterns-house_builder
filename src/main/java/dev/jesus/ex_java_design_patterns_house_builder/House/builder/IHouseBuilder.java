package dev.jesus.ex_java_design_patterns_house_builder.House.builder;

import dev.jesus.ex_java_design_patterns_house_builder.House.HouseEntity;

public interface IHouseBuilder {

  public HouseEntityBuilder hasFancyStatues(boolean hasFancyStatues);

  public HouseEntityBuilder hasGarage(boolean hasGarage);

  public HouseEntityBuilder hasGarden(boolean hasGarden);

  public HouseEntityBuilder hasSwimmingPool(boolean hasSwimmingPool);

  public HouseEntity build();
}
