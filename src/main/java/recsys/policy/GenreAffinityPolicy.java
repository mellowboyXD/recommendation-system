/*
 * GenreAffinityPolicy.java
 * Author: mellowbiyxd
 */

package recsys.policy;

import recsys.model.Content;
import recsys.model.Movie;
import recsys.model.User;

/*
 * Higher score if content matches user's preferred genres
 */
public class GenreAffinityPolicy extends Policy {

	public GenreAffinityPolicy() {
		super(2.5, 1.0);
	}

	@Override
	public double score(User user, Content content) {
		var favGenres = user.preferedGenres();
		double score = 0;

		for (String genre : content.getGenres()) {
			if (favGenres.contains(genre)) {
				score += getIncrement();
			} else {
				if (score > getDecrement()) {
					score -= getDecrement();
				}
			}
		}

		return score;
	}

	public static void main(String[] args) {
		var policy = new GenreAffinityPolicy();
		var user = new User("u101");
		var movie = new Movie("m100", "Marty Supreme", 125, 2025, "Josh Safdie");
		movie.setGenre("drama");

		var movie2 = new Movie("m101", "Uncut Gems", 150, 2010, "Safdie Brothers");
		movie2.setGenre("drama");
		movie2.setGenre("thriller");

		user.watch(movie, 120);

		System.out.println(movie.getTitle() + ": " + policy.score(user, movie));
		System.out.println(movie2.getTitle() + ": " + policy.score(user, movie2));
	}
}
