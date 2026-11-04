"""
Game state update module for the tank battle game.

This module implements the State class which handles updating the game state
based on events and conditions during gameplay.
"""

from typing import Dict, Any, Optional


class State:
    """Manages the game state updates and tracking."""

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
        Update the game state based on events and parameters.
        
        Args:
            event: Type of event that occurred (e.g., "hit", "destroyed", "level_up")
            **kwargs: Additional data for state updates
        """
        # Process different types of events
        if event == "hit":
            # Decrease health when hit
            if "damage" in kwargs:
                damage = kwargs["damage"]
                self._game_data["health"] -= damage
                if self._game_data["health"] <= 0:
                    self._game_data["health"] = 0
                    self._game_data["game_over"] = True
                    self._game_data["winner"] = "enemy"
                    
        elif event == "destroyed":
            # Increase score when enemy is destroyed
            self._game_data["score"] += 100
            
        elif event == "level_up":
            # Advance to next level
            self._game_data["level"] += 1
            
        elif event == "win":
            # Mark game as won
            self._game_data["game_over"] = True
            self._game_data["winner"] = "player"
            
        # Update with any additional key-value pairs provided
        for key, value in kwargs.items():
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
            "health": 100,
            "level": 1,
            "game_over": False,
            "winner": None
        }