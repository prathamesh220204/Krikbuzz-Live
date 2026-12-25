
package com.krikbuzz.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(
	    name = "predictions",
	    uniqueConstraints = {
	        @UniqueConstraint(
	            columnNames = {
	                "user_id",
	                "match_id",
	                "innings",
	                "over_number"
	            }
	        )
	    }
	)
public class Prediction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private AppUser user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "match_id", nullable = false)
    private CricketMatch match;

    private Integer innings;

    private Integer overNumber;

    @Column(nullable = false)
    private Integer predictedRuns;

    private Integer points = 0;

    private LocalDateTime createdAt;

    public Prediction() {
    }
    
    @Column
    private Integer actualRuns;

    @Column(nullable = false)
    private Boolean settled = false;

    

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

	public AppUser getUser() {
		return user;
	}

	public void setUser(AppUser user) {
		this.user = user;
	}

	public CricketMatch getMatch() {
		return match;
	}

	public void setMatch(CricketMatch match) {
		this.match = match;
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

	public Integer getPredictedRuns() {
		return predictedRuns;
	}

	public void setPredictedRuns(Integer predictedRuns) {
		this.predictedRuns = predictedRuns;
	}

	public Integer getPoints() {
		return points;
	}

	public void setPoints(Integer points) {
		this.points = points;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
    
	public Integer getActualRuns() {
		return actualRuns;
	}

	public void setActualRuns(Integer actualRuns) {
		this.actualRuns = actualRuns;
	}

	public Boolean getSettled() {
		return settled;
	}

	public void setSettled(Boolean settled) {
		this.settled = settled;
	}
}
