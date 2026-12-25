package com.setter.injection;

import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class QuestionWithMap2 {

	private int id;
	private String name;
	private Map<AnswerMap, User> answers;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Map<AnswerMap, User> getAnswers() {
		return answers;
	}

	public void setAnswers(Map<AnswerMap, User> answers) {
		this.answers = answers;
	}

	public void displayMap2Info() {
		System.out.println("question id:" + id);
		System.out.println("question name:" + name);
		System.out.println("Answers....");

		Set<Entry<AnswerMap, User>> set = answers.entrySet();

		Iterator<Entry<AnswerMap, User>> itr = set.iterator();

		while (itr.hasNext()) {
			Entry<AnswerMap, User> entry = itr.next();
			AnswerMap ans = entry.getKey();
			User user = entry.getValue();

			System.out.println("Answer Information:");
			System.out.println(ans);
			System.out.println("Posted By:");
			System.out.println(user);
		}
	}
}
