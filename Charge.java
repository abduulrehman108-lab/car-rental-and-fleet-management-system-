package com.driveeasy.crfms.billing;
import com.driveeasy.crfms.model.Booking;
public interface Charge { String label(); long amount(Booking b); }
