"""
Game state update module for the tank battle game.

This module implements the State class which handles updating the game state
based on events and interactions during the game.
"""

from typing import Dict, Any, Optional


class State:
    """Handles game state updates and management."""
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up initial game state with default values.
        """
        self._game_state: Dict[str, Any] = {
            "score": 0,
            "round": 1,
            "game_over": False,
            "winner": None
        }
    
    def update(self, event: Optional[str] = None, **kwargs) -> None:
        """
        Update the game state based on events or parameters.
        
        Args:
            event: Optional event name that triggered the state update
            **kwargs: Additional parameters to update the state with
        """
        # Handle different types of events
        if event == "collision":
            # Increase score when collision occurs
            self._game_state["score"] += 10
            
        elif event == "round_complete":
            # Advance to next round
            self._game_state["round"] += 1
            
        elif event == "game_over":
            # Mark game as over
            self._game_state["game_over"] = True
            self._game_state["winner"] = kwargs.get("winner", "Unknown")
            
        # Update state with any additional parameters
        for key, value in kwargs.items():
            self._game_state[key] = value
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            Dictionary containing the current game state
        """
        return self._game_state.copy()
    
    def reset(self) -> None:
        """
        Reset the game state to initial values.
        """
        self._game_state = {
            "score": 0,
            "round": 1,
            "game_over": False,
            "winner": None
        }