"""
Game state update module for the tank battle game.

This module implements the State class which handles updating the game state
based on events and conditions during gameplay.
"""

from typing import Dict, Any, Optional


class State:
    """Handles updating and managing the game state."""
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up the initial game state with default values.
        """
        self._game_data: Dict[str, Any] = {
            "score": 0,
            "health": 100,
            "level": 1,
            "game_over": False,
            "winner": None
        }
    
    def update(self, event: Optional[str] = None, **kwargs) -> None:
        """
        Update the game state based on events or conditions.
        
        Args:
            event: Type of event that occurred (e.g., "hit", "destroyed", "level_up")
            **kwargs: Additional data related to the event
        """
        # Handle different types of events
        if event == "hit":
            # Decrease health when hit
            self._game_data["health"] -= kwargs.get("damage", 10)
            
            # Check if game over condition is met
            if self._game_data["health"] <= 0:
                self._game_data["game_over"] = True
                self._game_data["winner"] = "enemy"
                
        elif event == "destroyed":
            # Increase score when enemy is destroyed
            self._game_data["score"] += kwargs.get("points", 100)
            
        elif event == "level_up":
            # Advance to next level
            self._game_data["level"] += 1
            
        elif event == "win":
            # Mark game as won
            self._game_data["game_over"] = True
            self._game_data["winner"] = "player"
            
        # General state updates
        if self._game_data["health"] <= 0:
            self._game_data["game_over"] = True
            
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            Dictionary containing all current game state data
        """
        return self._game_data.copy()
    
    def reset(self) -> None:
        """
        Reset the game state to initial values.
        """
        self._game_data = {
            "score": 0,
            "health": 100,
            "level": 1,
            "game_over": False,
            "winner": None
        }