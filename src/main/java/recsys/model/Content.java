/*
 * Content.java
 * Author: mellowboyxd
 */

package recsys.model;

import java.util.HashSet;
import java.util.Set;

public abstract class Content {
	private String id;
	private String title;
	private int durationMinutes;
	private Set<String> genres;

	public Content(String id, String title) {
		this.id = id;
		this.title = title;
		genres = new HashSet<>();
	}

	public Content(String id, String title, int durationMinutes) {
		this.id = id;
		this.title = title;
		this.durationMinutes = durationMinutes;
		genres = new HashSet<>();
	}

	public String getId() {
		return id;
	}

	public String getTitle() {
		return title;
	}

	public int getDurationMinutes() {
		return durationMinutes;
	}

	public void setGenre(String genre) {
		if (genre != null)
			genres.add(genre);
	}

	public void setGenre(String[] genres) {
		for (String genre : genres) {
			setGenre(genre);
		}
	}

	public Set<String> getGenres() {
		return genres;
	}

	public void setDurationMinutes(int durationMinutes) {
		if (durationMinutes > 0)
			this.durationMinutes = durationMinutes;
	}

	public boolean hasGenre(String genre) {
		return genres.contains(genre);
	}

	protected void addGenre(String genre) {
		if (!genres.contains(genre))
			genres.add(genre);
	}

	public abstract String describe();

	@Override
	public String toString() {
		return getTitle();
	}
}
