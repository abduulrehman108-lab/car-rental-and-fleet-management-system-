package com.driveeasy.crfms.billing;
import com.driveeasy.crfms.model.Booking; import org.springframework.stereotype.Component; import java.time.Duration;
@Component public class OneWayFee implements Charge {
  public String label(){ return "One-way fee"; }
  public long amount(Booking b){ return b.getReturnBranch().equals(b.getVehicle().getBranch())? 0 : 3000; }
}
