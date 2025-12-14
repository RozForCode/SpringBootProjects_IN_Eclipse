package ca.sheridancollege.chanprec.beans;

import org.springframework.lang.NonNull;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
@NoArgsConstructor
public class User {
		  Long userId;
		  @NonNull
		  String email;
		  @NonNull
		  String encryptedPassword;
		  @NonNull
		  Boolean enabled;
		
	}
