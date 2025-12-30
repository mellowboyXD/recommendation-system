/*
 * Movie.java
 * Author: mellowboyxd
 */

package recsys.model;

public class Movie extends Content {
	private int releaseYear;
	private String director;

	public Movie(String id, String title, int durationMinutes, int releaseYear, String director) {
		super(id, title, durationMinutes);
		this.releaseYear = releaseYear;
		this.director = director;
	}

	public int getReleaseYear() {
		return releaseYear;
	}

	public String getDirector() {
		return director;
	}

	@Override
	public String describe() {
		return "Movie name: " + getTitle() + ", "
				+ "Duration: " + getDurationMinutes() + " minutes, "
				+ "Directed by: " + director + ", "
				+ "Release year: " + releaseYear;
	}
}
