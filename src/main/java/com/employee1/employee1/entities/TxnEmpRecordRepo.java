package com.employee1.employee1.entities;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Data
@Table(name ="txn_emp_record" , schema = "emp")
@AllArgsConstructor
@NoArgsConstructor
public class TxnEmpRecordRepo {


	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	@Column(name="txn_id")
	private long txnId;
	
	@Column(name="num_of_rec")
	private int noOfRec;
	
	@Column(name="num_of_success")
	private int noOfSuccess;
	
	@Column(name="num_of_failure")
	private int noOfFailure;
	
	@Column(name="create_time")
	private Date createTime;

	
	
	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public long getTxnId() {
		return txnId;
	}

	public void setTxnId(long txnId) {
		this.txnId = txnId;
	}

	public int getNoOfRec() {
		return noOfRec;
	}

	public void setNoOfRec(int noOfRec) {
		this.noOfRec = noOfRec;
	}

	public int getNoOfSuccess() {
		return noOfSuccess;
	}

	public void setNoOfSuccess(int noOfSuccess) {
		this.noOfSuccess = noOfSuccess;
	}

	public int getNoOfFailure() {
		return noOfFailure;
	}

	public void setNoOfFailure(int noOfFailure) {
		this.noOfFailure = noOfFailure;
	}

	public Date getCreateTime() {
		return createTime;
	}

	public void setCreateTime(Date createTime) {
		this.createTime = createTime;
	}
	
	

}
