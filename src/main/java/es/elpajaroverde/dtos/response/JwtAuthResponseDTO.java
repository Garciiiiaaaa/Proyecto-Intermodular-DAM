package es.elpajaroverde.dtos.response;

public class JwtAuthResponseDTO {
    private String token;

    public JwtAuthResponseDTO(String token) {
        this.token = token;
    }

    public String getToken() {
        return token;
    }

}
