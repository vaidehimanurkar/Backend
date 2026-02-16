package notification_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
* Generic event coming on 'insurance' topic from other services.
* Examples of type: "policy", "payment", "claim"
* Example JSON:
* {
*   "userId": 123,
*   "type": "policy",
*   "message": "Your policy has been created"
* }
*/
@Data
@NoArgsConstructor
@AllArgsConstructor
public class InsuranceEvent {
private Long userId;
private String type;
private String message;
public Long getUserId() {
	// TODO Auto-generated method stub
	return null;
}
}