package etec.com.br.PestControlX.apppestcontrolx.api;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface AuthService {

    @POST("/auth/login")
    Call<LoginResponse> login(@Body LoginRequest request);

    @POST("/auth/register")
    Call<RegisterResponse> register(@Body RegisterRequest request);

    @POST("/auth/validar")
    Call<VerifyResponse> verify(@Body VerifyRequest request);
}