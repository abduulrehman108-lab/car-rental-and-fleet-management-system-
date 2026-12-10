package com.driveeasy.crfms.billing;
import com.driveeasy.crfms.model.Booking; import org.springframework.stereotype.Component; import java.time.Duration;
@Component public class DamageCharge implements Charge {
  public String label(){ return "Damage"; }
  public long amount(Booking b){ return b.getDamage(); }
}
