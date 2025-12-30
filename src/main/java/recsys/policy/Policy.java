/*
 * Policy.java
 * Author: mellowboyxd
 */

package recsys.policy;

import recsys.model.Content;
import recsys.model.User;

public abstract class Policy implements ScoringPolicy {
	private final double increment;
	private final double decrement;

	protected Policy(double increment, double decrement) {
		this.increment = increment;
		this.decrement = decrement;
	}

	public final double getIncrement() {
		return increment;
	}

	public final double getDecrement() {
		return decrement;
	}

	@Override
	public abstract double score(User user, Content content);
}
