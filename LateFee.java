package com.driveeasy.crfms.billing;
import com.driveeasy.crfms.model.Booking; import org.springframework.stereotype.Component; import java.time.Duration;
@Component public class LateFee implements Charge {
  public String label(){ return "Late fine"; }
  public long amount(Booking b){ return Math.max(0,(Duration.between(b.getEnd(),b.getReturnedAt()).toMinutes()+59)/60)*500; }
}
