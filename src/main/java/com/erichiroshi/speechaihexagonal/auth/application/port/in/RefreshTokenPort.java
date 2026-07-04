package com.erichiroshi.speechaihexagonal.auth.application.port.in;

import com.erichiroshi.speechaihexagonal.auth.application.input.RefreshTokenInput;
import com.erichiroshi.speechaihexagonal.auth.application.output.AuthenticationOutput;

/**
 * Driver Port — expõe o caso de uso de renovação de session (refresh token rotation).
 */
public interface RefreshTokenPort {

    AuthenticationOutput execute(RefreshTokenInput input);
}
