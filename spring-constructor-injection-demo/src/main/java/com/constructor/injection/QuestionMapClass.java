package com.constructor.injection;

import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class QuestionMapClass {

	private int id;
	private String name;
	private Map<AnswerMap, UserMap> answers;

	public QuestionMapClass(int id, String name, Map<AnswerMap, UserMap> answers) {
		super();
		this.id = id;
		this.name = name;
		this.answers = answers;
	}

	public void displayMap2Info() {
		System.out.println("question id:" + id);
		System.out.println("question name:" + name);
		System.out.println("Answers....");

		Set<Entry<AnswerMap, UserMap>> set = answers.entrySet();

		Iterator<Entry<AnswerMap, UserMap>> itr = set.iterator();

		while (itr.hasNext()) {
			Entry<AnswerMap, UserMap> entry = itr.next();
			AnswerMap ans = entry.getKey();
			UserMap user = entry.getValue();

			System.out.println("Answer Information:");
			System.out.println(ans);
			System.out.println("Posted By:");
			System.out.println(user);
		}
	}
}
