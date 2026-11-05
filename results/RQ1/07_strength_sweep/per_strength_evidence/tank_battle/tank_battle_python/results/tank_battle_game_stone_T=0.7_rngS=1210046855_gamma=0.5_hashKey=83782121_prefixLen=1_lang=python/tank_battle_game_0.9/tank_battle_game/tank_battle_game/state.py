"""
Game state management module for the tank battle game.

This module implements the State class which handles updates
to the game state based on game events and interactions.
"""

from typing import Dict, Any


class State:
    """Manages the overall game state and updates it based on events."""
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up default game state values.
        """
        self._game_data: Dict[str, Any] = {
            "score": 0,
            "health": 100,
            "level": 1,
            "game_over": False
        }
    
    def update(self) -> None:
        """
        Update the game state based on recent events.
        
        This method modifies the internal game state based on
        the current situation, such as scoring points, reducing
        health, or advancing levels.
        """
        # In a more complex implementation, this would check
        # for game conditions and update the state accordingly
        # For now, we'll just ensure the state remains consistent
        
        # Ensure score is non-negative
        if self._game_data["score"] < 0:
            self._game_data["score"] = 0
            
        # Ensure health stays within bounds
        if self._game_data["health"] > 100:
            self._game_data["health"] = 100
        elif self._game_data["health"] < 0:
            self._game_data["health"] = 0
            
        # Check if game is over
        if self._game_data["health"] <= 0:
            self._game_data["game_over"] = True