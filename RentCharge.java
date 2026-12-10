package com.driveeasy.crfms.billing;
import com.driveeasy.crfms.model.Booking; import org.springframework.stereotype.Component; import java.time.Duration;
@Component public class RentCharge implements Charge {
  public String label(){ return "Rent"; }
  public long amount(Booking b){ return b.days()*b.getVehicle().getDailyRate(); }
}
