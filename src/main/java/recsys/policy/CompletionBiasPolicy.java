/*
 * CompletionBiasPolicy.java
 * Author: mellowboyxd
 */

package recsys.policy;

import recsys.model.Content;
import recsys.model.Movie;
import recsys.model.User;

/*
 * Penalize content already heavily watched
 */
public class CompletionBiasPolicy extends Policy {
	public CompletionBiasPolicy() {
		super(1.3, 5.7);
	}

	@Override
	public double score(User user, Content content) {
		double score = 0;
		var watchHistory = user.getWatchHistory();

		if (watchHistory.containsKey(content)) {
			var watchTimeRatio = user.getWatchTimeRatio(content);
			if (watchTimeRatio >= 0.85) {
				// Harsh penalization
				score -= getDecrement();
			} else if (watchTimeRatio >= 0.63) {
				// Penalize
				score -= getDecrement() / 3;
			} else if (watchTimeRatio > 0.15) {
				// Continue watching
				score += getIncrement() / 3;
			} else if (watchTimeRatio > 0.08) {
				score += getIncrement() / 2;
			} else {
				// Continue watching
				score += getIncrement();
			}
		}

		return score;
	}

	public static void main(String[] args) {
		var user = new User("u100");
		var movie = new Movie("m100", "Avengers: Endgame", 189, 2018, "Russo Brothers");
		var movie2 = new Movie("m101", "Avatar", 186, 2012, "James Cameroune");

		user.watch(movie, 10);
		user.watch(movie2, 120);

		var policy = new CompletionBiasPolicy();
		System.out.println(movie.getTitle() + ": (" + user.getWatchTimeRatio(movie) + ") "
				+ policy.score(user, movie));
		System.out.println(movie2.getTitle() + ": (" + user.getWatchTimeRatio(movie2) + ") "
				+ policy.score(user, movie2));
	}
}
