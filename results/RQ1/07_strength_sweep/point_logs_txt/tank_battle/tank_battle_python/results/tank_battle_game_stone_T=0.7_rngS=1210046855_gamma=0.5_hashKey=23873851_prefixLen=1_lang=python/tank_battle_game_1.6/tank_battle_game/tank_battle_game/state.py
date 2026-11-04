"""
Game state management module for the tank battle game.

This module implements the game state update logic which handles
the progression and management of the game's current state.
"""

from typing import Dict, Any


class State:
    """Manages the overall state of the tank battle game."""

    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up the initial game state with default values.
        """
        self._game_state: Dict[str, Any] = {
            "score": 0,
            "health": 100,
            "level": 1,
            "game_over": False,
            "winner": None
        }

    def update(self) -> None:
        """
        Update the game state based on current conditions.
        
        This method would typically check for win/lose conditions,
        update scores, health, and other game variables.
        """
        # Example state updates - in a real implementation this would
        # contain more complex logic based on game events
        if self._game_state["health"] <= 0:
            self._game_state["game_over"] = True
            self._game_state["winner"] = "Enemy"
        elif self._game_state["score"] >= 1000:
            self._game_state["game_over"] = True
            self._game_state["winner"] = "Player"
        
        # Increment level every 500 points
        if self._game_state["score"] >= 500 * self._game_state["level"]:
            self._game_state["level"] += 1

    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            A dictionary containing the current game state variables.
        """
        return self._game_state.copy()

    def set_state(self, state: Dict[str, Any]) -> None:
        """
        Set the game state to a new value.
        
        Args:
            state: Dictionary containing new game state values
        """
        self._game_state.update(state)

    def reset(self) -> None:
        """
        Reset the game state to initial values.
        """
        self._game_state = {
            "score": 0,
            "health": 100,
            "level": 1,
            "game_over": False,
            "winner": None
        }