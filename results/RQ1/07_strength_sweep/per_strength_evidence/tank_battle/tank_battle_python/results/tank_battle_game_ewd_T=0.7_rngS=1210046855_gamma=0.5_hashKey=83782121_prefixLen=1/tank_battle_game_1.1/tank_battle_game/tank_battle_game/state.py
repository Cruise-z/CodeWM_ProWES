"""
Game state update module for the tank battle game.

This module implements the State class which handles updating the game state
based on events and interactions within the game.
"""

from typing import Dict, Any, Optional


class State:
    """Handles updating and managing the overall game state."""
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up initial game state with default values.
        """
        self._game_data: Dict[str, Any] = {
            "score": 0,
            "round": 1,
            "game_over": False,
            "winner": None
        }
    
    def update(self, event: Optional[str] = None, data: Optional[Dict[str, Any]] = None) -> None:
        """
        Update the game state based on events and provided data.
        
        Args:
            event: Type of event that occurred (e.g., "collision", "round_end")
            data: Additional data related to the event
        """
        if data is None:
            data = {}
        
        # Handle different types of events
        if event == "collision":
            # Increase score when collision occurs
            self._game_data["score"] += 10
            
        elif event == "round_end":
            # Advance to next round
            self._game_data["round"] += 1
            
        elif event == "game_over":
            # End the game
            self._game_data["game_over"] = True
            if data.get("winner"):
                self._game_data["winner"] = data["winner"]
                
        # Update any additional data provided
        for key, value in data.items():
            if key in self._game_data:
                self._game_data[key] = value
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            Dictionary containing current game state information
        """
        return self._game_data.copy()
    
    def reset(self) -> None:
        """
        Reset the game state to initial values.
        """
        self._game_data = {
            "score": 0,
            "round": 1,
            "game_over": False,
            "winner": None
        }