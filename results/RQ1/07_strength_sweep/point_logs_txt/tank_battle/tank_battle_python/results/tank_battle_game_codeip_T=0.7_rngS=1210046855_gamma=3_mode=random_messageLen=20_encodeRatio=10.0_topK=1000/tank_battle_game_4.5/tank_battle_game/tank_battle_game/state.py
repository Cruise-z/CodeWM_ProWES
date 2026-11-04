"""
Game state management module for the tank battle game.

This module implements the State class with methods to update
the game state based on events like collisions.
"""

from typing import Dict, Any


class State:
    """Manages the overall game state and updates it based on game events."""

    def __init__(self) -> None:
        """Initialize the game state with default values."""
        self._game_data: Dict[str, Any] = {
            "score": 0,
            "lives": 3,
            "level": 1,
            "is_game_over": False
        }

    def update(self) -> None:
        """
        Update the game state when an event occurs.
        
        This method is called when a collision is detected to update
        relevant game state variables such as score, lives, etc.
        """
        # Increment score when a projectile hits a boundary
        self._game_data["score"] += 10
        
        # Decrement lives when a projectile hits a boundary
        self._game_data["lives"] -= 1
        
        # Check if game is over
        if self._game_data["lives"] <= 0:
            self._game_data["is_game_over"] = True

    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            Dict[str, Any]: A dictionary containing all game state variables.
        """
        return self._game_data.copy()

    def reset(self) -> None:
        """
        Reset the game state to initial values.
        
        This method can be used to restart the game or reset levels.
        """
        self._game_data = {
            "score": 0,
            "lives": 3,
            "level": 1,
            "is_game_over": False
        }