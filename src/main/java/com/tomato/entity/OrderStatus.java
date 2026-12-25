package com.tomato.entity;

public class OrderStatus {
	
	    CREATED
	    ACCEPTED,
	    PREPARING;
		private CREATED READY_FOR_PICKUP;
		CREATED ASSIGNED;
		CREATED PICKED_UP;
		CREATED DELIVERED;
		CREATED CANCELLED;


		public void setREADY_FOR_PICKUP(CREATED rEADY_FOR_PICKUP) {
			READY_FOR_PICKUP = rEADY_FOR_PICKUP;
		}


		public static CREATED getREADY_FOR_PICKUP() {
			// TODO Auto-generated method stub
			return null;
		}
}


