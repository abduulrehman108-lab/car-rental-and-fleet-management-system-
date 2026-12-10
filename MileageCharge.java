package com.driveeasy.crfms.billing;
import com.driveeasy.crfms.model.Booking; import org.springframework.stereotype.Component; import java.time.Duration;
@Component public class MileageCharge implements Charge {
  public String label(){ return "Extra mileage"; }
  public long amount(Booking b){ return Math.max(0,b.getOdometerIn()-b.getOdometerOut()-b.days()*200)*30; }
}
