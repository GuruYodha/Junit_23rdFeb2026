package com.training.junit;
import lombok.Data;

@Data
public class OrderItem {
	private Product product;
		private int quantity;
		
		public OrderItem(Product product,int quantity) {
			this.product=product;
			this.quantity=quantity;
		}
		
		public double getItemTotal() {
			return product.getPrice()* quantity;
			}
		public void processItem() {
			product.reduceStock(quantity);
		}
}
