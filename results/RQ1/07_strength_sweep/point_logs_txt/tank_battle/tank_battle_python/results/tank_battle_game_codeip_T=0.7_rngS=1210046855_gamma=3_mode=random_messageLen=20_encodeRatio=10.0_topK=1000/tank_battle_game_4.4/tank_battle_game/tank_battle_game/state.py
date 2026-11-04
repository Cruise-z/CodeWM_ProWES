"""
Game state management module for the tank battle game.

This module implements the State class with methods to update and manage
the overall game state.
"""

from typing import Dict, Any


class State:
    """Manages the overall game state including scores, round information, etc."""

    def __init__(self) -> None:
        """Initialize the game state with default values."""
        self._game_data: Dict[str, Any] = {
            "score": 0,
            "round": 1,
            "game_over": False
        }

    def update(self) -> None:
        """
        Update the game state based on game events.
        
        This method is called when significant game events occur,
        such as collisions, scoring, or round changes.
        """
        # Increment score when a projectile hits something
        self._game_data["score"] += 10
        
        # Check if game should end based on some condition
        # For simplicity, we'll just increment round number
        self._game_data["round"] += 1
        
        # In a more complex game, this could check win/lose conditions
        # and set game_over flag accordingly

    def get_data(self) -> Dict[str, Any]:
        """
        Get current game state data.
        
        Returns:
            Dict[str, Any]: Dictionary containing current game state information.
        """
        return self._game_data.copy()

    def reset(self) -> None:
        """
        Reset the game state to initial values.
        
        This method can be used to restart the game or reset a level.
        """
        self._game_data = {
            "score": 0,
            "round": 1,
            "game_over": False
        }