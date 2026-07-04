package com.erichiroshi.speechaihexagonal.auth.application.port.in;

import com.erichiroshi.speechaihexagonal.auth.application.input.AuthenticationInput;
import com.erichiroshi.speechaihexagonal.auth.application.output.AuthenticationOutput;

/**
 * Driver Port — expõe o caso de uso de autenticação (login).
 */
public interface AuthenticateUserPort {

    AuthenticationOutput execute(AuthenticationInput input);
}
