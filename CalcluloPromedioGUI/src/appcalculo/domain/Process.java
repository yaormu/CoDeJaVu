package appcalculo.domain;

import java.awt.Color;
import java.util.ArrayList;

public class Process {

	/*
	public double calculateAverage(double note1, double note2, double note3) {
		double prom = (note1 + note2 + note3) / 3;
		return prom;
	}
	*/
	
	private ArrayList<Person> listPersons = new ArrayList<>();
	
	public double calculateAverage(Person person) {
		return (person.getNote1() + person.getNote2() + person.getNote3()) / 3;
	}

	public String calculateFinal(double average) {
		if (average > 3.5) {
			return "APROBADO";
		} else {
			return "REPROBADO";
		}
	}

	public void registerBD(Person student) {
		//System.out.println("Registro en BD");
		//System.out.println(student);	
		listPersons.add(student);
	}

	
	public void printStudentList() {
		System.out.println("============ Datos para BD: ============");
		for (Person person : listPersons) {
			System.out.println(person);
		}
	}

	public Person getStudent(String doc) {
		Person people = null;
		
		for (Person person : listPersons) {
			if (person.getDocument().equals(doc)) {
				people = person;
			}
		}
		return people;
	} 

}
