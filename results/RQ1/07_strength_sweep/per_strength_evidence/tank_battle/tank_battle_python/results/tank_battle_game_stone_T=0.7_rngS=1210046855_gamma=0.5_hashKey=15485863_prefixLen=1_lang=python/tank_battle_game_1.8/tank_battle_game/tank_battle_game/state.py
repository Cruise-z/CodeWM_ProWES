"""
Game state update module for the tank battle game.

This module implements the State class which handles updating the game state
based on events and interactions during the game.
"""

from typing import Dict, Any, Optional


class State:
    """Handles game state updates and management for the tank battle game."""
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up the initial game state with default values.
        """
        self.game_data: Dict[str, Any] = {
            "score": 0,
            "round_number": 1,
            "game_over": False,
            "winner": None
        }
    
    def update(self, event: Optional[str] = None, **kwargs) -> None:
        """
        Update the game state based on events or interactions.
        
        Args:
            event: Type of event that occurred (e.g., "collision", "round_end")
            **kwargs: Additional data related to the event
        """
        # Handle different types of events
        if event == "collision":
            # Increase score when collision occurs
            self.game_data["score"] += 10
            
        elif event == "round_end":
            # Move to next round
            self.game_data["round_number"] += 1
            
        elif event == "game_over":
            # End the game
            self.game_data["game_over"] = True
            self.game_data["winner"] = kwargs.get("winner", None)
            
        # Update any additional state data passed in kwargs
        for key, value in kwargs.items():
            if key in self.game_data:
                self.game_data[key] = value
            else:
                # Add new state variables if needed
                self.game_data[key] = value
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            Dictionary containing current game state information
        """
        return self.game_data.copy()
    
    def reset(self) -> None:
        """
        Reset the game state to initial values.
        """
        self.game_data = {
            "score": 0,
            "round_number": 1,
            "game_over": False,
            "winner": None
        }