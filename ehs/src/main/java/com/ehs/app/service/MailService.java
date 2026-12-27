package com.ehs.app.service;
import java.util.Optional;
import java.util.Properties;
import javax.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ehs.app.exception.ApplicationException;
import com.ehs.app.login.model.EmailConfiguration;
import com.ehs.app.login.repository.EmailConfigurationRepository;

@Service
@Transactional(rollbackFor = { ApplicationException.class, Exception.class })
public class MailService implements IMailService {

	@Autowired
	private JavaMailSender emailSender;

	@Autowired
	EmailConfigurationRepository emailConfigurationRepository;

	@Override
	@Async
	public void sendMail(String to, String cc, String[] mailIds, String msgBody, String msgSubject)throws ApplicationException, Exception {
//		to="gsbarhate@ruchagroup.com";
//		System.out.println(mailIds.length);
//		for(int i=0;i<mailIds.length;i++) {
//			System.out.println(mailIds[i]);
//		}
//		System.out.println(to+"  to");
//		System.out.println(cc+"  cc");
//		System.out.println(msgBody);
//		System.out.println(msgSubject);
		try {
			Optional<EmailConfiguration> getEmailConfigurationDetails = emailConfigurationRepository.findById((long)1);
            JavaMailSenderImpl mailSender = (JavaMailSenderImpl) this.emailSender;
            // Set new mail server properties dynamically
            System.out.println();
            mailSender.setHost(getEmailConfigurationDetails.get().getHostName());
            mailSender.setPort(getEmailConfigurationDetails.get().getPortNo());
            mailSender.setUsername(getEmailConfigurationDetails.get().getUserName());
            mailSender.setPassword(getEmailConfigurationDetails.get().getUserPassword());

            Properties props = mailSender.getJavaMailProperties();
            props.put("mail.smtp.auth", "true");
            props.put("mail.smtp.starttls.enable", "true");

            // Create a MimeMessage
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);
            message.setFrom(getEmailConfigurationDetails.get().getUserFrom());
            long mailIdLength=mailIds.length;
            if (mailIdLength != 0 && cc == null && to != null) {
                helper.setTo(to);
                helper.setCc(mailIds);
            } else if (mailIdLength != 0 && cc != null && to == null) {
                helper.setTo(mailIds);
                helper.setCc(cc);
            } else if (mailIdLength != 0 && cc == null && to == null) {
                helper.setTo(mailIds);
            } else {
                helper.setTo(to);
            }

            helper.setSubject(msgSubject);
            helper.setText(msgBody, true);

            // Send the email
           // mailSender.send(message);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

	}

}
