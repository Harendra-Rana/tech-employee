package com.employee1.employee1.controllers;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import javax.crypto.SecretKey;
import javax.imageio.ImageIO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.employee1.employee1.config.SecurityContext;
import com.employee1.employee1.dtos.SignInRequestDto;
import com.employee1.employee1.dtos.SignUpDto;
import com.employee1.employee1.entities.SignUp;
import com.employee1.employee1.repositoies.SignUpRepository;
import com.employee1.employee1.services.SignUpService;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.HttpSession;

//import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

	
	@Autowired
	private SignUpService signUpService;
	
	@Autowired
	private SignUpRepository signUpRepository;
	
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	
	@PostMapping("/signup")
	public ResponseEntity<String> createSignUp(@RequestBody SignUpDto signUpDto){
		
			String signUp = signUpService.createSignUp(signUpDto);
				
				if (signUp.equals("Signup successful")) {
				
					return ResponseEntity.ok(signUp);
				
				}else {
					
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(signUp);
				}
		
	}
		
	
//	----------------------------------------------
	
//	@PostMapping("/signIn")
//	public ResponseEntity<SignInResponseDto> signIn(@RequestBody SignInRequestDto signinReqDto){
//		
//		SignInResponseDto signInResponse = signUpService.signIn(signinReqDto);
//		
//		if (signInResponse.isSuccess()) {
//			
//			return ResponseEntity.ok(signInResponse);
//		
//		} else {
//			
//			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(signInResponse);
//    }

//  }
	
	
	
//	-----------------------------------------------
	
	
//	@PostMapping("/signOut")
//	public ResponseEntity<String> logout(HttpServletRequest request) {
//        String authHeader = request.getHeader("Authorization");
//
//        if (authHeader != null && authHeader.startsWith("Bearer ")) {
//            String token = authHeader.substring(7);
//            // Optional: blacklist the token if you're tracking them
//            // tokenBlacklistService.blacklist(token);
//
//            return ResponseEntity.ok("Logout successful");
//        }
//        
//        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("No Token Provide");
//	}    
	
	
	
//	@PostMapping("/login")
//	public String loginMethod(@RequestBody SignInRequestDto signinReqDto){
//		
//		String verifiedUser = signUpService.verifyUser(signinReqDto);
//		return verifiedUser;
//		
//	}
	
	
	
//	@PostMapping("/login")
//	public ResponseEntity<?> signIn(@RequestBody SignInRequestDto signinReqDto) throws BadCredentialsException {
//		String input = signinReqDto.getEmail();
//		SignUp user=null;
//		
//
//		if ((input == null || input.isBlank())) {
//			throw new BadCredentialsException("Username or email must be provided");
//		}
//
//		if (input != null && !input.isEmpty()) {
//		    user = signUpRepository.findByEmail(input).get();
//		}
//
//		if (user == null) {
//			throw new BadCredentialsException("Invalid username/email or password");
//		}
//
//		if (!passwordEncoder.matches(signinReqDto.getPassword(), user.getPassword())) {
//			throw new BadCredentialsException("Invalid email or password");
//		}
//
//		// Generate JWT manually
//		SecretKey key = Keys.hmacShaKeyFor(SecurityContext.JWT_KEY.getBytes());
//
//		String jwt = Jwts.builder().setIssuer("instagram").setIssuedAt(new Date())
//				.setExpiration(new Date(System.currentTimeMillis() + 60 * 1000)) // 30 mins
//				.claim("username", user.getEmail()).claim("authorities", "") // you can populate roles here if needed
//				.signWith(key).compact();
//
//		// Return token in response body + header
//
//		return ResponseEntity.ok().header(SecurityContext.HEADER, "Bearer " + jwt).body(Map.of("token", jwt));
//	}
	
	
	
	@PostMapping("/login")
	public ResponseEntity<?> signIn(@RequestBody SignInRequestDto signinReqDto) throws BadCredentialsException {
		String input = signinReqDto.getEmail();
		SignUp user=null;
		

		if ((input == null || input.isBlank())) {
			throw new BadCredentialsException("Username or email must be provided");
		}

		if (input != null && !input.isEmpty()) {
		    user = signUpRepository.findByEmail(input).get();
		}

		if (user == null) {
			throw new BadCredentialsException("Invalid username/email or password");
		}

		if (!passwordEncoder.matches(signinReqDto.getPassword(), user.getPassword())) {
			throw new BadCredentialsException("Invalid email or password");
		}

		// Generate JWT manually
		SecretKey key = Keys.hmacShaKeyFor(SecurityContext.JWT_KEY.getBytes());

		String jwt = Jwts.builder().setIssuer("corporate").setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis() + 60 * 1000)) // 1 mins
				.claim("username", user.getEmail()).claim("authorities", "") // you can populate roles here if needed
				.signWith(key).compact();

		// Return token in response body + header

		return ResponseEntity.ok().header(SecurityContext.HEADER, "Bearer " + jwt).body(Map.of("token", jwt));
	}
	
	
	@GetMapping("/captcha/generate")
    public Map<String, String> generateCaptcha(HttpSession session) throws Exception {
        int iTotalChars = 6;
        int iHeight = 40;
        int iWidth = 150;
        Font fntStyle1 = new Font("Arial", Font.BOLD, 30);
        Random randChars = new Random();

        char data[] = {
                'a','b','c','d','e','f','g','h','m','n','p','q','r','s','t','u','w',
                'x','y','z','A','B','C','D','E','F','G','H','J','K','L','M','N',
                'P','Q','R','S','T','U','V','W','X','Y','Z','2','3','4','5','6',
                '7','8','9'
        };

        char index[] = new char[iTotalChars];
        for (int i = 0; i < index.length; i++) {
            int ran = randChars.nextInt(data.length);
            index[i] = data[ran];
        }
        String captchaCode = new String(index);

        // Generate captcha image
        BufferedImage biImage = new BufferedImage(iWidth, iHeight, BufferedImage.TYPE_INT_RGB);
        Graphics2D g2dImage = biImage.createGraphics();
        g2dImage.setColor(new Color(0, 123, 255));
        g2dImage.fillRect(0, 0, biImage.getWidth(), biImage.getHeight());
        g2dImage.setFont(fntStyle1);
        g2dImage.setColor(Color.WHITE);

        for (int i = 0; i < iTotalChars; i++) {
            if (i % 2 == 0) {
                g2dImage.drawString(captchaCode.substring(i, i + 1), 25 * i, 24);
            } else {
                g2dImage.drawString(captchaCode.substring(i, i + 1), 25 * i, 35);
            }
        }
        g2dImage.dispose();

        // Save in session
        session.setAttribute("captcha_security", captchaCode);

        // Convert image to Base64 string
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ImageIO.write(biImage, "jpeg", baos);
        String base64Image = Base64.getEncoder().encodeToString(baos.toByteArray());

        // Return both text & image (for Postman testing)
        Map<String, String> result = new HashMap<>();
        result.put("captcha", captchaCode);  // normally you don’t send this, but useful for Postman test
        result.put("image", "data:image/jpeg;base64," + base64Image);

        return result;
    }
	
	
	
	@PostMapping("/captcha/validate")
    public String validateCaptcha(@RequestParam("captcha") String userCaptcha, HttpSession session) {
        String sessionCaptcha = (String) session.getAttribute("captcha_security");
        if (sessionCaptcha != null && sessionCaptcha.equalsIgnoreCase(userCaptcha)) {
            return "✅ Captcha validated successfully!";
        }
        return "❌ Invalid captcha!";
    }
	
	
	
}
