package com.mailsender;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MailController {
	
	@Autowired
	MailService ms;
	
	@PostMapping ("/sendmail")
	public String sendMail(@RequestBody Mail m) {
		return ms.sendMail(m.getTomail(),m.getSubject(),m.getBody());
	}
	
	@PostMapping ("/sendtxt")
	public String sendTxt(@RequestBody Mail m,String filepath) {
		return ms.sendTxt(m.getTomail(),m.getSubject(),m.getBody(),filepath);
	}

}
