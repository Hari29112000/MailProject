package com.mailsender;

import java.io.File;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileSystemResource;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Service
public class MailService {
	
	@Autowired
	private JavaMailSender jms;

	// to send the messages to mail
	public String sendMail(String tomail, String subject, String body) {
		
		SimpleMailMessage smm=new SimpleMailMessage();
		smm.setFrom("harirv2001@gamil.com");
	    smm.setTo(tomail);
		smm.setSubject(subject);
		smm.setText(body);
		jms.send(smm);
		
		return "Mail SendSuccessfully to : "+tomail;
	}

	
	
	//to send the documents to mail
	public String sendTxt(String tomail, String subject, String body, String filepath)  {
		
		try {
		MimeMessage messges=jms.createMimeMessage();
		
		MimeMessageHelper helper = new MimeMessageHelper(messges,true);
		helper.setFrom("harirv2001@gamil.com");
		helper.setTo(tomail);
		helper.setSubject(subject);
		helper.setText(body);
		
		 FileSystemResource file = new FileSystemResource(new File("C:\\Users\\dell\\Desktop\\Notes\\abi.txt"));
         helper.addAttachment(file.getFilename(), file);

		jms.send(messges);
		return "Document successfully to : "+ tomail;
		
		}
		
		catch (MessagingException e) {
            e.printStackTrace();
            return "Error while sending mail: " + e.getMessage();
        }
	}

}
