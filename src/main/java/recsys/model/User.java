/*
 * User.java
 * Author: mellowboyxd
 */

package recsys.model;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class User {
	private String id;
	private Map<Content, Integer> watchHistory;

	public User(String id) {
		this.id = id;
		watchHistory = new HashMap<>();
	}

	public String getId() {
		return id;
	}

	public Map<Content, Integer> getWatchHistory() {
		return watchHistory;
	}

	public void watch(Content content, int minutes) {
		if (!watchHistory.containsKey(content))
			watchHistory.put(content, minutes);
	}

	public final double getWatchTimeRatio(Content content) {
		if (!watchHistory.containsKey(content))
			return 0.0;

		return (double) watchHistory.get(content) / (double) content.getDurationMinutes();
	}

	public Set<String> preferedGenres() {
		Content[] keys = watchHistory.keySet().toArray(Content[]::new);
		Set<String> genres = new HashSet<>();
		for (Content content : keys) {
			var itGenres = content.getGenres().iterator();
			while (itGenres.hasNext()) {
				String genre = itGenres.next();
				double watchTimeRatio = getWatchTimeRatio(content);
				if (!genres.contains(genre) && watchTimeRatio > 0.50) {
					genres.add(genre);
				}
			}
		}
		return genres;
	}

	public static void main(String[] args) {
		var john = new User("u100");
		var titanic = new Movie("100", "Titanic", 185, 1978, "James Cameroune");
		var newHope = new Movie("101", "Star Wars - A New Hope", 190, 2000, "George Lucas");

		titanic.setGenre("History");
		titanic.setGenre("Drama");
		titanic.setGenre("Romance");

		newHope.setGenre("Sci-Fi");
		newHope.setGenre("Drama");

		john.watch(titanic, 30);
		john.watch(newHope, 170);

		var pref = john.preferedGenres();
		System.out.println(pref);
	}
}
