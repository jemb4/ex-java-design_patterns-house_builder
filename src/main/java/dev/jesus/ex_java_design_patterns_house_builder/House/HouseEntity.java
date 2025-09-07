package dev.jesus.ex_java_design_patterns_house_builder.House;

import dev.jesus.ex_java_design_patterns_house_builder.House.builder.HouseEntityBuilder;

public class HouseEntity {

  private boolean hasGarage;
  private boolean hasFancyStatues;
  private boolean hasGarden;
  private boolean hasSwimmingPool;

  public static HouseEntityBuilder builder() {
    return new HouseEntityBuilder();
  }

  public boolean hasGarage() {
    return hasGarage;
  }

  public void setHasGarage(boolean hasGarage) {
    this.hasGarage = hasGarage;
  }

  public boolean hasFancyStatues() {
    return hasFancyStatues;
  }

  public void setHasFancyStatues(boolean hasFancyStatues) {
    this.hasFancyStatues = hasFancyStatues;
  }

  public boolean hasGarden() {
    return hasGarden;
  }

  public void setHasGarden(boolean hasGarden) {
    this.hasGarden = hasGarden;
  }

  public boolean hasSwimmingPool() {
    return hasSwimmingPool;
  }

  public void setHasSwimmingPool(boolean hasSwimmingPool) {
    this.hasSwimmingPool = hasSwimmingPool;
  }

}
