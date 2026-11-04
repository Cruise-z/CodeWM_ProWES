"""
Game state management module for the tank battle game.

This module implements the State class which handles updating and managing
the overall game state during gameplay.
"""

from typing import Dict, Any, Optional


class State:
    """Manages the overall game state and updates it accordingly."""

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

    def update(self) -> None:
        """
        Update the game state based on current game conditions.
        
        This method would typically check for win/lose conditions,
        update scores, health, and other game variables.
        """
        # In a real implementation, this would contain logic to
        # update the game state based on events and conditions
        # For now, we'll just ensure the state remains consistent
        
        # Example state updates (these would be more complex in reality)
        if self._game_data["health"] <= 0:
            self._game_data["game_over"] = True
            self._game_data["winner"] = "Enemy"
        elif self._game_data["score"] >= 1000:
            self._game_data["game_over"] = True
            self._game_data["winner"] = "Player"
        
        # Increment level if score threshold is met
        if self._game_data["score"] >= self._game_data["level"] * 500:
            self._game_data["level"] += 1

    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            Dict[str, Any]: A dictionary containing all current game state data.
        """
        return self._game_data.copy()

    def set_state(self, new_state: Dict[str, Any]) -> None:
        """
        Set the game state to a new value.
        
        Args:
            new_state: Dictionary containing the new game state data.
        """
        self._game_data.update(new_state)

    def reset(self) -> None:
        """
        Reset the game state to its initial values.
        """
        self._game_data = {
            "score": 0,
            "health": 100,
            "level": 1,
            "game_over": False,
            "winner": None
        }