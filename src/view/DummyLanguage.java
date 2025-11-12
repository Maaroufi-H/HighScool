package view;

import javax.sound.midi.Soundbank;

import entities.Person;

public class DummyLanguage implements ILanguage
{

	@Override
	public String translate(String code) 
	{
		return code;
	}

	@Override
	public String render(Person p) {
		// TODO Auto-generated method stub
		return "oups.dummy class ! ";
	}

	
	
	
	
}
