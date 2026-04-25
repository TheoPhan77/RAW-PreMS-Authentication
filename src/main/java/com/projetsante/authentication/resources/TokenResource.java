package com.projetsante.authentication.resources;

import lombok.Data;
import java.util.Date;

@Data
public class TokenResource {
    private String token;
    private Date issuedAt;

    public TokenResource(String token, Date issuedAt) {
        this.token = token;
        this.issuedAt = issuedAt;
    }
}
