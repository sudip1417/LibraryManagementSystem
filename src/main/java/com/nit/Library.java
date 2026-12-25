package com.nit;

public class Library {
	static
	{
		System.out.println("Library Static Block Executed");
	}
	{
		System.out.println( "Library Non-Static Block Executed");
	}
	public Library() {
		System.out.println("Library Constructor Executed");
	}
	public void addBook()
	{
		System.out.println("Book Added Successfully");
	}
	public void issueBook()
	{
		System.out.println("Book Issued Successfully");
	}
	public void returnBook()
	{
		System.out.println("Book Returned Successfully");
	}
	public void searchBook()
	{
		System.out.println("Book Found Successfully");
	}
	public void display()
	{
		System.out.println("Welcome to Central Library");
		addBook();
		issueBook();
		returnBook();
		searchBook();
	}
	
}
