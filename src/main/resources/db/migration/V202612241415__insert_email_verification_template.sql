SET @template_id = UUID_TO_BIN('a3b6e728-4c91-4f52-8d13-7e09b2c645fa');

INSERT INTO notification_templates (id, name)
VALUES (
    @template_id,
    'EMAIL_VERIFICATION'
);

INSERT INTO template_contents (id, template_id, subject, body)
VALUES (
    UUID_TO_BIN(UUID()),
    @template_id,
    'Verificá tu correo electrónico | {{applicationName}}',
    '<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Verificación de correo electrónico</title>
</head>
<body style="margin:0;padding:24px;background-color:#f3f4f6;font-family:Arial,sans-serif;color:#111827;">

    <table role="presentation" width="100%" cellspacing="0" cellpadding="0">
        <tr>
            <td align="center">
                <table role="presentation" width="100%" cellspacing="0" cellpadding="0"
                       style="max-width:560px;background-color:#ffffff;border-radius:12px;">

                    <tr>
                        <td style="padding:32px 32px 24px;text-align:center;border-bottom:1px solid #e5e7eb;">
                            <span style="font-size:28px;font-weight:bold;">
                                {{applicationName}}
                            </span>
                        </td>
                    </tr>

                    <tr>
                        <td style="padding:32px;">
                            <h1 style="margin:0 0 24px;font-size:24px;text-align:center;">
                                Verificá tu correo electrónico
                            </h1>

                            <p style="font-size:16px;line-height:1.6;">
                                ¡Hola, {{firstName}}!
                            </p>

                            <p style="font-size:16px;line-height:1.6;">
                                Gracias por registrarte. Para completar la creación
                                de tu cuenta, necesitamos confirmar tu dirección
                                de correo electrónico.
                            </p>

                            <p style="font-size:16px;line-height:1.6;">
                                Ingresá el siguiente código de verificación
                                en la aplicación:
                            </p>

                            <table role="presentation" width="100%" cellspacing="0" cellpadding="0"
                                   style="margin:24px 0;background-color:#f3f4f6;border-radius:8px;">
                                <tr>
                                    <td align="center" style="padding:24px;">
                                        <p style="margin:0 0 12px;font-size:12px;color:#6b7280;letter-spacing:1px;">
                                            CÓDIGO DE VERIFICACIÓN
                                        </p>

                                        <span style="font-family:monospace;font-size:36px;font-weight:bold;letter-spacing:8px;">
                                            {{otp}}
                                        </span>
                                    </td>
                                </tr>
                            </table>

                            <p style="font-size:14px;line-height:1.6;text-align:center;">
                                Este código es válido durante
                                <strong>{{expirationMinutes}} minutos</strong>
                                y solo puede utilizarse una vez.
                            </p>

                            <hr style="border:0;border-top:1px solid #e5e7eb;margin:24px 0;">

                            <p style="font-size:14px;color:#6b7280;line-height:1.6;">
                                Si no solicitaste la creación de una cuenta,
                                podés ignorar este correo.
                                No compartas este código con nadie.
                            </p>
                        </td>
                    </tr>

                    <tr>
                        <td style="padding:24px 32px;background-color:#f9fafb;border-radius:0 0 12px 12px;text-align:center;">
                            <p style="margin:0 0 12px;font-size:12px;color:#6b7280;">
                                Este correo fue generado automáticamente.
                                Por favor, no respondas a este mensaje.
                            </p>

                            <p style="margin:0;font-size:12px;color:#6b7280;">
                                &copy; {{year}} {{applicationName}}
                            </p>
                        </td>
                    </tr>

                </table>
            </td>
        </tr>
    </table>

</body>
</html>'
);