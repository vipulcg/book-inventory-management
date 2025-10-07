package com.CG.project.model;

import jakarta.persistence.*;

@Entity
@Table(name="inventory")
public class Inventory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "InventoryID")
	private int inventoryId;
    @Column(name = "ISBN")
	private String isbn;
    @Column(name = "Ranks")
	private int ranks;
    @Column(name = "Purchased")
	private Boolean purchased = false;


	public Inventory() {}

	public Inventory(String isbn, Integer ranks) {
		this.isbn = isbn;
		this.ranks = ranks;
	}

	public Integer getInventoryId() {
		return inventoryId;
	}

	public String getIsbn() {
		return isbn;
	}

	public void setIsbn(String isbn) {
		this.isbn = isbn;
	}

	public Integer getRanks() {
		return ranks;
	}

	public void setRanks(Integer status) {
		this.ranks = status;
	}

	public Boolean getPurchased() {
		return purchased;
	}

	public void setPurchased(Boolean purchased) {
		this.purchased = purchased;
	}



}
