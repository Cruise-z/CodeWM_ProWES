"""
Game state update module for the tank battle game.

This module implements the State class which handles updating the game state
based on events and conditions during gameplay.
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
            "health": 100,
            "level": 1,
            "game_over": False,
            "winner": None
        }
    
    def update(self, event: Optional[str] = None, **kwargs) -> None:
        """
        Update the game state based on events or conditions.
        
        Args:
            event: Type of event that occurred (e.g., "hit", "miss", "level_up")
            **kwargs: Additional data related to the event
        """
        # Process different types of events
        if event == "hit":
            # Increase score when a target is hit
            self.game_data["score"] += 10
            # Decrease health when hit
            self.game_data["health"] -= 5
            
        elif event == "miss":
            # Decrease score when a shot misses
            self.game_data["score"] = max(0, self.game_data["score"] - 5)
            
        elif event == "level_up":
            # Advance to next level
            self.game_data["level"] += 1
            # Reset health when advancing levels
            self.game_data["health"] = 100
            
        elif event == "game_over":
            # End the game
            self.game_data["game_over"] = True
            self.game_data["winner"] = kwargs.get("winner", None)
            
        # Apply any additional state changes passed as keyword arguments
        for key, value in kwargs.items():
            if key in self.game_data:
                self.game_data[key] = value
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            Dictionary containing the current game state data
        """
        return self.game_data.copy()
    
    def reset(self) -> None:
        """
        Reset the game state to initial values.
        """
        self.game_data = {
            "score": 0,
            "health": 100,
            "level": 1,
            "game_over": False,
            "winner": None
        }