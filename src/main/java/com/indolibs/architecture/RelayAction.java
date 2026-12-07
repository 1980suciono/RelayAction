package com.indolibs.architecture;

import java.util.ArrayList;
import java.util.List;

public class RelayAction implements SimpleAction{
	 
	private final List<SimpleAction> actions = new ArrayList<>();
	
	public RelayAction(){}
	
	public RelayAction(SimpleAction action){
		if (action != null) {
			actions.add(action);
		}
	}
	
	public void execute(Object... args){
		for (SimpleAction action : actions) {
			if (action != null) {
				action.execute(args);
			}
		}
	}

    public void addActionListener(SimpleAction action) {
		if (action != null && !actions.contains(action)) {
			actions.add(action);
		}
    }

    public void removeActionListener(SimpleAction action) {
		if (action != null) {
			actions.remove(action);
		}
    }
  
}