package org.ics.auth.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name="login_sessions")
public class LoginSession
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long sessionId;
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    private String jwtToken;
    private LocalDateTime loginTime;
    private LocalDateTime expiryTime; ;
    private String ipAddress;
    private String deviceInfo;

    public LoginSession() {
    }
    public LoginSession(User user, String jwtToken, LocalDateTime loginTime, LocalDateTime expiryTime, String ipAddress, String deviceInfo) {
        this.user = user;
        this.jwtToken = jwtToken;
        this.loginTime = loginTime;
        this.expiryTime = expiryTime;
        this.ipAddress = ipAddress;
        this.deviceInfo = deviceInfo;
    }
    public Long getSessionId() {
        return sessionId;
    }
    public void setSessionId(Long sessionId) {
        this.sessionId = sessionId;
    }
    public User getUser() {
        return user;
    }
    public void setUser(User user) {
        this.user = user;
    }
    public String getJwtToken() {
        return jwtToken;
    }
    public void setJwtToken(String jwtToken) {
        this.jwtToken = jwtToken;
    }
    public LocalDateTime getLoginTime() {
        return loginTime;
    }
    public void setLoginTime(LocalDateTime loginTime) {
        this.loginTime = loginTime;
    }
    public void LocalDateTime(LocalDateTime loginTime) {
        this.loginTime = loginTime;
    }
    public LocalDateTime getExpiryTime() {
        return expiryTime;
    }
    public void setExpiryTime(LocalDateTime expiryTime) {
        this.expiryTime = expiryTime;
    }
    public String getIpAddress() {
        return ipAddress;
    }
    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }
    public String getDeviceInfo() {
        return deviceInfo;
    }
    public void setDeviceInfo(String deviceInfo) {
        this.deviceInfo = deviceInfo;
    }
}
