/*
 * RecommendationEngine.java
 * Author: mellowboyxd
 */

package recsys.engine;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import recsys.model.Content;
import recsys.model.Movie;
import recsys.model.User;
import recsys.policy.CompletionBiasPolicy;
import recsys.policy.FreshnessPolicy;
import recsys.policy.GenreAffinityPolicy;
import recsys.policy.Policy;

public class RecommendationEngine {
	private List<Policy> policies;
	private int topN;

	public RecommendationEngine() {
		topN = 10;
		policies = new LinkedList<>();

		policies.add(new GenreAffinityPolicy());
		policies.add(new CompletionBiasPolicy());
		policies.add(new FreshnessPolicy());
	}

	public int getTopN() {
		return topN;
	}

	public void setTopN(int topN) {
		if (topN > 0)
			this.topN = topN;
	}

	public List<Content> recommend(User user, List<Content> catalog) {
		Map<Content, Double> recommendations = new LinkedHashMap<>();
		for (Content content : catalog) {
			double score = finalScore(user, content);
			recommendations.put(content, score);
		}

		var sortedMap = sortByScore(recommendations);

		var topCatalog = new ArrayList<Content>();
		var itCatalog = sortedMap.keySet().iterator();
		while (itCatalog.hasNext() && topCatalog.size() < topN) {
			topCatalog.add(itCatalog.next());
		}

		return topCatalog;
	}

	public String getScore(User user, Content content) {
		return String.format("%.2f", finalScore(user, content));
	}

	private double finalScore(User user, Content content) {
		double score = 0;
		for (Policy policy : policies) {
			score += policy.score(user, content);
		}
		return score;
	}

	private Map<Content, Double> sortByScore(Map<Content, Double> recommendations) {
		return recommendations.entrySet()
				.stream()
				.sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
				.collect(Collectors.toMap(
						Map.Entry::getKey,
						Map.Entry::getValue,
						(oldVal, newVal) -> oldVal,
						LinkedHashMap::new));
	}

	public static void main(String[] args) {
		var engine = new RecommendationEngine();
		var user = new User("u100");
		var m1 = new Movie("m100", "Spider-man", 135, 2008, "Unknown");
		var m2 = new Movie("m101", "Avengers", 115, 2013, "Josh Weadon");
		var m3 = new Movie("m102", "Oppenheimer", 189, 2022, "Christopher Nolan");
		var catalog = new ArrayList<Content>();

		m1.setGenre(new String[] { "sci-fi", "fantasy", "drama" });
		m2.setGenre(new String[] { "sci-fi", "fantasy", "drama" });
		m3.setGenre(new String[] { "drama", "documentary" });

		catalog.add(m2);
		catalog.add(m3);
		catalog.add(m1);

		user.watch(m1, 115);

		System.out.println(engine.recommend(user, catalog));
	}
}
