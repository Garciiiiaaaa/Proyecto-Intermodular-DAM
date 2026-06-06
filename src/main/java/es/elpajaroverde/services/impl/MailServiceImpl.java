package es.elpajaroverde.services.impl;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import es.elpajaroverde.models.Reserva;
import es.elpajaroverde.services.IMailService;
import jakarta.mail.internet.MimeMessage;

@Service
public class MailServiceImpl implements IMailService {

	private final JavaMailSender mailSender;

	public MailServiceImpl(JavaMailSender mailSender) {
		super();
		this.mailSender = mailSender;
	}

	@Value("${app.base.url}")
    private String baseUrl;

    @Value("${spring.mail.username}")
    private String fromEmail;
	
	@Override
	public void enviarConfirmacionReserva(Reserva reserva) {
	    try {
	        MimeMessage msg = mailSender.createMimeMessage();
	        MimeMessageHelper helper = new MimeMessageHelper(msg, true, "UTF-8");
	        helper.setFrom(fromEmail, "El Pájaro Verde");
	        helper.setTo(reserva.getCliente().getEmail());
	        helper.setSubject("Reserva confirmada – El Pájaro Verde");
	        helper.setText(buildHtml(reserva), true);
	        mailSender.send(msg);
	      } catch (Exception e) {
	        System.err.println("[EmailService] Error al enviar email de confirmación: " + e.getMessage());
	      }
	}
	
	@Override
	public void enviarSolicitudValoracion(Reserva reserva) {
	    try {
	        MimeMessage msg = mailSender.createMimeMessage();
	        MimeMessageHelper helper = new MimeMessageHelper(msg, true, "UTF-8");
	        helper.setFrom(fromEmail, "El Pájaro Verde");
	        helper.setTo(reserva.getCliente().getEmail());
	        helper.setSubject("¿Cómo fue tu estancia? – El Pájaro Verde");
	        helper.setText(buildValoracionHtml(reserva), true);
	        mailSender.send(msg);
	      } catch (Exception e) {
	        System.err.println("[EmailService] Error al enviar email de valoración: " + e.getMessage());
	      }
		
	}

	@Override
	public void enviarCancelacionReserva(Reserva reserva) {
		// TODO Auto-generated method stub

	}
	
	private String buildValoracionHtml(Reserva r) {
	    String url = baseUrl + "/valoracion/" + r.getReviewToken();
	    return """
	        <!DOCTYPE html><html lang="es"><head><meta charset="UTF-8"></head>
	        <body style="margin:0;padding:0;background:#f5f4f0;font-family:'Segoe UI',Arial,sans-serif;">
	          <div style="max-width:600px;margin:40px auto;background:#fff;border-radius:16px;overflow:hidden;box-shadow:0 4px 24px rgba(0,0,0,.08);">
	            <div style="background:#2d5a27;padding:36px 32px;text-align:center;">
	              <h1 style="color:#fff;margin:0;font-size:22px;">El Pájaro Verde</h1>
	              <p style="color:#a8d5a2;margin:6px 0 0;font-size:13px;">Casa Rural</p>
	            </div>
	            <div style="padding:36px 32px;text-align:center;">
	              <h2 style="color:#1a1a1a;margin:0 0 12px;">¿Cómo fue tu estancia, %s?</h2>
	              <p style="color:#555;margin:0 0 28px;line-height:1.6;">Esperamos que hayas disfrutado de tu visita del %s al %s.<br>Tu opinión nos ayuda a mejorar y a otros viajeros a decidir.</p>
	              <a href="%s" style="display:inline-block;background:#2d5a27;color:#fff;text-decoration:none;padding:14px 32px;border-radius:8px;font-weight:600;font-size:15px;">Dejar mi valoración</a>
	            </div>
	            <div style="background:#f5f4f0;padding:20px 32px;text-align:center;">
	              <p style="color:#999;font-size:11px;margin:0;">El Pájaro Verde · Casa Rural · elpajaroverde.es</p>
	            </div>
	          </div>
	        </body></html>
	        """
	        .formatted(r.getCliente().getNombre(), r.getFechaInicio(), r.getFechaFin(), url);
	  }

	  private String buildHtml(Reserva r) {
	    return """
	        <!DOCTYPE html><html lang="es"><head><meta charset="UTF-8"></head>
	        <body style="margin:0;padding:0;background:#f5f4f0;font-family:'Segoe UI',Arial,sans-serif;">
	          <div style="max-width:600px;margin:40px auto;background:#fff;border-radius:16px;overflow:hidden;box-shadow:0 4px 24px rgba(0,0,0,.08);">
	            <div style="background:#2d5a27;padding:36px 32px;text-align:center;">
	              <h1 style="color:#fff;margin:0;font-size:22px;"> El Pájaro Verde</h1>
	              <p style="color:#a8d5a2;margin:6px 0 0;font-size:13px;">Casa Rural</p>
	            </div>
	            <div style="padding:36px 32px;">
	              <h2 style="color:#1a1a1a;margin:0 0 8px;">¡Reserva confirmada!</h2>
	              <p style="color:#555;margin:0 0 28px;">Hola <strong>%s</strong>, tu pago se ha procesado correctamente.</p>
	              <div style="background:#f8f7f4;border-radius:12px;padding:24px;margin-bottom:28px;">
	                <table style="width:100%%;border-collapse:collapse;font-size:14px;">
	                  <tr><td style="padding:7px 0;color:#666;"> Entrada</td><td style="text-align:right;font-weight:600;">%s</td></tr>
	                  <tr><td style="padding:7px 0;color:#666;"> Salida</td><td style="text-align:right;font-weight:600;">%s</td></tr>
	                  <tr><td style="padding:7px 0;color:#666;"> Personas</td><td style="text-align:right;font-weight:600;">%d</td></tr>
	                  <tr style="border-top:1px solid #e5e3de;">
	                    <td style="padding:12px 0 0;font-weight:700;">Total pagado</td>
	                    <td style="padding:12px 0 0;font-weight:700;color:#2d5a27;text-align:right;font-size:18px;">%s €</td>
	                  </tr>
	                </table>
	              </div>
	            </div>
	            <div style="background:#f5f4f0;padding:20px 32px;text-align:center;">
	              <p style="color:#999;font-size:11px;margin:0;">El Pájaro Verde · Casa Rural · elpajaroverde.es</p>
	            </div>
	          </div>
	        </body></html>
	        """
	        .formatted(
	            r.getCliente().getNombre(),
	            r.getFechaInicio(), r.getFechaFin(),
	            r.getNumPersonas(),
	            r.getPrecioTotal().toPlainString());
	  }



}
