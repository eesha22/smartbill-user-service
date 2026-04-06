package com.smartbill.user_service.exception;

import java.time.LocalDateTime;

public class ErrorResponse {
  private int status;
  private String message;
  private LocalDateTime timestamp;

  //Getters 
  public int getStatus(){
    return status;
  }
  public String getMessage(){
    return message;
  }
  public LocalDateTime getTimestamp(){
    return timestamp;
  }



  //constructor
  public ErrorResponse(int status, String message){
    this.status=status;
    this.message=message;
    this.timestamp= LocalDateTime.now();
  }
}
