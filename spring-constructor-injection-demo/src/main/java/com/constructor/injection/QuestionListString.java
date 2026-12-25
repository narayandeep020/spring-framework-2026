package com.constructor.injection;

import java.util.Iterator;
import java.util.List;

public class QuestionListString {

	private int id;
	private String name;
	private List<String> answers;

	public QuestionListString() {
	}

	public QuestionListString(int id, String name, List<String> answers) {
		super();
		this.id = id;
		this.name = name;
		this.answers = answers;
	}

	public void displayList1Info() {
		System.out.println(id + " " + name);
		System.out.println("answers are:");

		Iterator<String> itr = answers.iterator();
		while (itr.hasNext()) {
			System.out.println(itr.next());
		}
	}
}
