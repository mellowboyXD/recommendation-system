/*
 * Series.java
 * Author: mellowboyxd
 */

package recsys.model;

public class Series extends Content {
	private int episodes;
	private int seasons;
	private int releaseYear;

	public Series(String id, String title, int episodes, int seasons, int releaseYear) {
		super(id, title);
		this.episodes = episodes;
		this.seasons = seasons;
		this.releaseYear = releaseYear;
	}

	public int getEpisodes() {
		return episodes;
	}

	public int getSeasons() {
		return seasons;
	}

	public int getReleaseYear() {
		return releaseYear;
	}

	@Override
	public String describe() {
		return "Series name: " + getTitle() + ", "
				+ "Number of episodes: " + episodes + ", "
				+ "Number of seasons: " + seasons + ", "
				+ "Release year: " + releaseYear;
	}
}
