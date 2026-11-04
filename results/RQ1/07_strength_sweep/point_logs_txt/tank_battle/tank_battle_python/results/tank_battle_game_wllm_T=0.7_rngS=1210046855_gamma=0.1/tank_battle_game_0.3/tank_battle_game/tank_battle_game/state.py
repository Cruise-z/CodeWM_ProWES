"""
Game state update module for the tank battle game.

This module implements the State class which handles updating the game state
based on events and interactions during the game.
"""

from typing import Dict, Any, Optional


class State:
    """Handles updating and managing the overall game state."""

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
        Update the game state based on current conditions.
        
        This method processes any changes to the game state such as
        score updates, health changes, level progression, or game end conditions.
        """
        # Example state updates - in a real implementation this would
        # process events from other components and update accordingly
        
        # Increment score (placeholder logic)
        if "score" in self._game_data:
            self._game_data["score"] += 10
            
        # Check for game over conditions (placeholder logic)
        if "health" in self._game_data and self._game_data["health"] <= 0:
            self._game_data["game_over"] = True
            self._game_data["winner"] = "Enemy"
            
        # Level progression (placeholder logic)
        if "score" in self._game_data and self._game_data["score"] >= 100:
            self._game_data["level"] += 1
            # Reset score for next level
            self._game_data["score"] = 0

    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            Dict[str, Any]: Current game state data.
        """
        return self._game_data.copy()

    def set_state(self, new_state: Dict[str, Any]) -> None:
        """
        Set the game state to a new value.
        
        Args:
            new_state: Dictionary containing new game state data.
        """
        self._game_data.update(new_state)

    def reset(self) -> None:
        """
        Reset the game state to initial values.
        
        Clears all game data and resets to default starting conditions.
        """
        self._game_data = {
            "score": 0,
            "health": 100,
            "level": 1,
            "game_over": False,
            "winner": None
        }