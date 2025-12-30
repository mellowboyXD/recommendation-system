/*
 * FreshnessPolicy.java
 * Author: mellowboyxd
 */

package recsys.policy;

import recsys.model.Content;
import recsys.model.User;

public class FreshnessPolicy extends Policy {
	public FreshnessPolicy() {
		super(3.5, 0.3);
	}

	@Override
	public double score(User user, Content content) {
		var watchHistory = user.getWatchHistory();
		if (!watchHistory.containsKey(content)) {
			return getIncrement();
		}

		return -getDecrement();
	}
}
