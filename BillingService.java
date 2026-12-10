package com.driveeasy.crfms.billing;
import com.driveeasy.crfms.model.Booking; import org.springframework.stereotype.Service; import java.util.*;
@Service public class BillingService {
  private final List<Charge> charges;
  public BillingService(List<Charge> charges){ this.charges=charges; }
  public void generate(Booking b){
    long total=0; StringBuilder s=new StringBuilder();
    for(Charge c:charges){ long a=c.amount(b); total+=a; if(a>0) s.append(c.label()).append(": Rs ").append(a).append('\n'); }
    long left=b.getDeposit()-total;
    s.append("Total: Rs ").append(total).append("\nDeposit: Rs ").append(b.getDeposit())
     .append(left>=0?"\nRefund: Rs ":"\nBalance due: Rs ").append(Math.abs(left));
    b.bill(total,s.toString());
  }
}
