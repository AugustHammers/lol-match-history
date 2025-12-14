package com.harryaugie.lol_match_history.model;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Game {
  @Id
  @GeneratedValue
  private Long pkid;
  private LocalDate date;
  private LocalTime duration;
  private String blueTeamName;
  private String redTeamName;
  private int blueTotalKills;
  private int redTotalKills;
  private String blueTop;
  private String blueJgl;
  private String blueMid;
  private String blueAdc;
  private String blueSup;
  private String redTop;
  private String redJgl;
  private String redMid;
  private String redAdc;
  private String redSup;
  private String result;
  private Long seriesPkid;
  private int gameInSeries;
  private Long draftPkid;

  public Long getPkid() {
    return pkid;
  }

  public void setPkid(Long pkid) {
    this.pkid = pkid;
  }

  public LocalDate getDate() {
    return date;
  }

  public void setDate(LocalDate date) {
    this.date = date;
  }

  public LocalTime getDuration() {
    return duration;
  }

  public void setDuration(LocalTime duration) {
    this.duration = duration;
  }

  public String getBlueTeamName() {
    return blueTeamName;
  }

  public void setBlueTeamName(String blueTeamName) {
    this.blueTeamName = blueTeamName;
  }

  public String getRedTeamName() {
    return redTeamName;
  }

  public void setRedTeamName(String redTeamName) {
    this.redTeamName = redTeamName;
  }

  public int getBlueTotalKills() {
    return blueTotalKills;
  }

  public void setBlueTotalKills(int blueTotalKills) {
    this.blueTotalKills = blueTotalKills;
  }

  public int getRedTotalKills() {
    return redTotalKills;
  }

  public void setRedTotalKills(int redTotalKills) {
    this.redTotalKills = redTotalKills;
  }

  public String getBlueTop() {
    return blueTop;
  }

  public void setBlueTop(String blueTop) {
    this.blueTop = blueTop;
  }

  public String getBlueJgl() {
    return blueJgl;
  }

  public void setBlueJgl(String blueJgl) {
    this.blueJgl = blueJgl;
  }

  public String getBlueMid() {
    return blueMid;
  }

  public void setBlueMid(String blueMid) {
    this.blueMid = blueMid;
  }

  public String getBlueAdc() {
    return blueAdc;
  }

  public void setBlueAdc(String blueAdc) {
    this.blueAdc = blueAdc;
  }

  public String getBlueSup() {
    return blueSup;
  }

  public void setBlueSup(String blueSup) {
    this.blueSup = blueSup;
  }

  public String getRedTop() {
    return redTop;
  }

  public void setRedTop(String redTop) {
    this.redTop = redTop;
  }

  public String getRedJgl() {
    return redJgl;
  }

  public void setRedJgl(String redJgl) {
    this.redJgl = redJgl;
  }

  public String getRedMid() {
    return redMid;
  }

  public void setRedMid(String redMid) {
    this.redMid = redMid;
  }

  public String getRedAdc() {
    return redAdc;
  }

  public void setRedAdc(String redAdc) {
    this.redAdc = redAdc;
  }

  public String getRedSup() {
    return redSup;
  }

  public void setRedSup(String redSup) {
    this.redSup = redSup;
  }

  public String getResult() {
    return result;
  }

  public void setResult(String result) {
    this.result = result;
  }

  public Long getSeriesPkid() {
    return seriesPkid;
  }

  public void setSeriesPkid(Long seriesPkid) {
    this.seriesPkid = seriesPkid;
  }

  public int getGameInSeries() {
    return gameInSeries;
  }

  public void setGameInSeries(int gameInSeries) {
    this.gameInSeries = gameInSeries;
  }

  public Long getDraftPkid() {
    return draftPkid;
  }

  public void setDraftPkid(Long draftPkid) {
    this.draftPkid = draftPkid;
  }
}
