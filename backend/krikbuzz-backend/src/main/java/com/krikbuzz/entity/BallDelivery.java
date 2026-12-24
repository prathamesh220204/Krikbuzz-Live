
package com.krikbuzz.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(
    name = "ball_deliveries",
    uniqueConstraints = {
        @UniqueConstraint(
            columnNames = {"match_id", "seq"}
        )
    }
)
public class BallDelivery {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "match_id", nullable = false)
    private CricketMatch match;

    @Column(nullable = false)
    private Long seq;

    private Integer innings;

    private Integer overNumber;

    private Integer ballNumber;

    private String batter;

    private String bowler;

    private Integer runs = 0;

    private Integer extras = 0;

    private Boolean wicket = false;

    private String commentary;

    private LocalDateTime createdAt;
    
    private Boolean legalDelivery = true;

    public BallDelivery() {
    }

    @PrePersist
    public void onCreate() {
        createdAt = LocalDateTime.now();
    }
    
 // Generate getters and setters
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public CricketMatch getMatch() {
		return match;
	}

	public void setMatch(CricketMatch match) {
		this.match = match;
	}

	public Long getSeq() {
		return seq;
	}

	public void setSeq(Long seq) {
		this.seq = seq;
	}

	public Integer getInnings() {
		return innings;
	}

	public void setInnings(Integer innings) {
		this.innings = innings;
	}

	public Integer getOverNumber() {
		return overNumber;
	}

	public void setOverNumber(Integer overNumber) {
		this.overNumber = overNumber;
	}

	public Integer getBallNumber() {
		return ballNumber;
	}

	public void setBallNumber(Integer ballNumber) {
		this.ballNumber = ballNumber;
	}

	public String getBatter() {
		return batter;
	}

	public void setBatter(String batter) {
		this.batter = batter;
	}

	public String getBowler() {
		return bowler;
	}

	public void setBowler(String bowler) {
		this.bowler = bowler;
	}

	public Integer getRuns() {
		return runs;
	}

	public void setRuns(Integer runs) {
		this.runs = runs;
	}

	public Integer getExtras() {
		return extras;
	}

	public void setExtras(Integer extras) {
		this.extras = extras;
	}

	public Boolean getWicket() {
		return wicket;
	}

	public void setWicket(Boolean wicket) {
		this.wicket = wicket;
	}

	public String getCommentary() {
		return commentary;
	}

	public void setCommentary(String commentary) {
		this.commentary = commentary;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

    
	public Boolean getLegalDelivery() {
	    return legalDelivery;
	}

	public void setLegalDelivery(Boolean legalDelivery) {
	    this.legalDelivery = legalDelivery;
	}
    
    
}
