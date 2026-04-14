package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String senderAccount;
    private String receiverAccount;
    private BigDecimal amount;
    private String status;
    private LocalDateTime timestamp;
	public void setSenderAccount(String fromAcc) {
		// TODO Auto-generated method stub
		
	}
	public void setTimestamp(LocalDateTime now) {
		// TODO Auto-generated method stub
		
	}
	public void setReceiverAccount(String toAcc) {
		// TODO Auto-generated method stub
		
	}
	public void setStatus(String string) {
		// TODO Auto-generated method stub
		
	}
	public void setAmount(BigDecimal amount2) {
		// TODO Auto-generated method stub
		
	}

    // REMOVE all the "public void setSenderAccount... TODO" methods. 
    // Lombok's @Data automatically creates them correctly.
}