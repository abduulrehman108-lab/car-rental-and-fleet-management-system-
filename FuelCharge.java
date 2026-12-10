package com.driveeasy.crfms.billing;
import com.driveeasy.crfms.model.Booking; import org.springframework.stereotype.Component; import java.time.Duration;
@Component public class FuelCharge implements Charge {
  public String label(){ return "Fuel shortfall"; }
  public long amount(Booking b){ return Math.max(0,b.getFuelOut()-b.getFuelIn())*150L; }
}
