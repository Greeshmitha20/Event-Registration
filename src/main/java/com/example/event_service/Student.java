package com.example.event_service;

public class Student {
		private String id;
		private String name;
		private String mail;
		private String registeredEvent;
		// Updated Constructor
		public Student(String id, String name, String mail, String registeredEvent) {
		this.id = id;
		this.name = name;
		this.mail = mail;
		this.registeredEvent = registeredEvent;
		}

		// Getters and Setters
		public String getId() { return id;
		}
		public void setId(String id) { this.id = id; }
		public String getName() { return name; }
		public void setName(String name) { this.name = name; }
		public String getMail() { return mail; }
		public void setMail(String mail) { this.mail = mail; }

		public String getRegisteredEvent() { return registeredEvent; }
		public void setRegisteredEvent(String registeredEvent) { this.registeredEvent = registeredEvent; }
		}
		