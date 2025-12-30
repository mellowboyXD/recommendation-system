/*
 * Main.java
 * Author: mellowboyxd
 */

package recsys.app;

import java.util.ArrayList;
import java.util.List;

import recsys.engine.RecommendationEngine;
import recsys.model.Content;
import recsys.model.Movie;
import recsys.model.Series;
import recsys.model.User;

public class Main {

	public static void setupContents(List<Content> contents) {
		contents.add(new Movie("m100", "Superman", 130, 2025, "James Gunn"));
		contents.add(new Movie("m101", "Oppenheimer", 180, 2023, "Christopher Nolan"));
		contents.add(new Movie("m102", "Now you see me: Now you don't", 113, 2025, "Ruben Fleischer"));
		contents.add(new Movie("m103", "Spider-man: No Way Home", 148, 2021, "Jon Watts"));
		contents.add(new Movie("m104", "Dunkirk", 106, 2017, "Christopher Nolan"));
		contents.add(new Movie("m105", "Mickey 17", 139, 2025, "Bong Joon Ho"));
		contents.add(new Series("tv100", "The Boys", 32, 5, 2016));
		contents.add(new Series("tv101", "Breaking Bad", 62, 5, 2008));
		contents.add(new Series("tv102", "The Penguin", 8, 1, 2024));
		contents.add(new Movie("m106", "Eternity", 113, 2025, "David Freyne"));
		contents.add(new Movie("m107", "The Notebook", 124, 2004, "Nick Cassavetes"));

		contents.get(0).setGenre(new String[] { "Sci-fi", "Superhero", "Action", "Adventure" });
		contents.get(1).setGenre(new String[] { "Thriller", "Drama", "Historical Fiction" });
		contents.get(2).setGenre(new String[] { "Comedy", "Crime-film", "Adventure", "Mystery" });
		contents.get(3).setGenre(
				new String[] { "Action", "Superhero", "Romance", "Comedy", "Sci-fi", "Adventure" });
		contents.get(4).setGenre(
				new String[] { "War", "Action", "Thriller", "Adventure", "Historical Fiction" });
		contents.get(5).setGenre(new String[] { "Sci-fi", "Comedy", "Action", "Thriller" });

		contents.get(6).setGenre(new String[] { "Comedy", "Action", "Superhero", "Sci-fi", "Drama" });
		contents.get(6).setDurationMinutes(2100);
		contents.get(7).setGenre(new String[] { "Thriller", "Comedy", "Crime", "Gangster" });
		contents.get(7).setDurationMinutes(3100);
		contents.get(8).setGenre(new String[] { "Crime", "Drama", "Adventure", "Superhero" });
		contents.get(8).setDurationMinutes(460);

		contents.get(9).setGenre(new String[] { "Romance", "Comedy" });
		contents.get(10).setGenre(new String[] { "Romance", "Drama", "Melodrama" });
	}

	public static void main(String[] args) {
		var contents = new ArrayList<Content>();
		var u1 = new User("u100");
		var engine = new RecommendationEngine();

		setupContents(contents);
		u1.watch(contents.get(0), 125);
		u1.watch(contents.get(1), 170);
		u1.watch(contents.get(7), 2567);
		u1.watch(contents.get(10), 200);

		engine.setTopN(20);
		var recommended = engine.recommend(u1, contents);
		for (Content content : recommended) {
			System.out.println(content.getTitle() + " (" + engine.getScore(u1, content) + ")");
		}
	}
}
