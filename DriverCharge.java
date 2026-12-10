package com.driveeasy.crfms.billing;
import com.driveeasy.crfms.model.Booking; import org.springframework.stereotype.Component; import java.time.Duration;
@Component public class DriverCharge implements Charge {
  public String label(){ return "Driver"; }
  public long amount(Booking b){ return b.isWithDriver()? b.days()*2500 : 0; }
}
