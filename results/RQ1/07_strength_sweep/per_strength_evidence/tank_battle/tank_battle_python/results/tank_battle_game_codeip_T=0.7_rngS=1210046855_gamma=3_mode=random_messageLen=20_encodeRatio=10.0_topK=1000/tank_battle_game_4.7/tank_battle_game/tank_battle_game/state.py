"""
Game state management module for the tank battle game.

This module implements the State class with methods to update
the game state based on events like collisions.
"""

from typing import Dict, Any


class State:
    """Manages the game state and updates it based on game events."""

    def __init__(self) -> None:
        """Initialize the game state with default values."""
        self._game_data: Dict[str, Any] = {
            "score": 0,
            "lives": 3,
            "level": 1,
            "game_over": False
        }

    def update(self) -> None:
        """
        Update the game state when an event occurs.
        
        In this simple implementation, when a collision occurs,
        we reduce the player's lives and increment the score.
        If lives reach zero, the game is marked as over.
        """
        # Increment score
        self._game_data["score"] += 10
        
        # Decrement lives
        self._game_data["lives"] -= 1
        
        # Check if game is over
        if self._game_data["lives"] <= 0:
            self._game_data["game_over"] = True
            
        # Increment level every 50 points
        if self._game_data["score"] % 50 == 0:
            self._game_data["level"] += 1

    def get_data(self) -> Dict[str, Any]:
        """
        Get the current game state data.
        
        Returns:
            Dict[str, Any]: A dictionary containing all game state information.
        """
        return self._game_data.copy()

    def reset(self) -> None:
        """Reset the game state to initial values."""
        self._game_data = {
            "score": 0,
            "lives": 3,
            "level": 1,
            "game_over": False
        }