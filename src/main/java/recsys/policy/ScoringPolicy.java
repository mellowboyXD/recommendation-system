/*
 * ScoringPolicy.java
 * Author: mellowboyxd
 */

package recsys.policy;

import recsys.model.Content;
import recsys.model.User;

public interface ScoringPolicy {
	double score(User user, Content content);
}
