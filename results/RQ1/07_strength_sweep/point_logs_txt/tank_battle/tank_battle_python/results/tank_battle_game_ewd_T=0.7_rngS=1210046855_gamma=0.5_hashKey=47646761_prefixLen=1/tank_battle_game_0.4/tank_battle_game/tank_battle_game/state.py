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
        
        This method processes any changes to the game state such as
        score updates, health changes, level progression, or game end conditions.
        """
        # Example state updates - in a real implementation this would
        # process events from other components and update accordingly
        
        # For now, we'll just ensure the state remains consistent
        # with basic validation
        self._validate_state()
        
        # Placeholder for actual state update logic
        # This could include:
        # - Updating scores based on hits
        # - Reducing health when hit
        # - Checking win/lose conditions
        # - Managing level progression
        
        # Example: increment score (would normally be based on events)
        if not self._game_state["game_over"]:
            self._game_state["score"] += 1

    def _validate_state(self) -> None:
        """
        Validate the current game state to ensure consistency.
        
        This private method ensures that all state values remain within
        acceptable ranges and that the game state is logically consistent.
        """
        # Ensure health stays within valid range
        if self._game_state["health"] < 0:
            self._game_state["health"] = 0
        elif self._game_state["health"] > 100:
            self._game_state["health"] = 100
            
        # Ensure score doesn't go negative
        if self._game_state["score"] < 0:
            self._game_state["score"] = 0
            
        # Ensure level is at least 1
        if self._game_state["level"] < 1:
            self._game_state["level"] = 1
            
        # Check for game over condition
        if self._game_state["health"] <= 0:
            self._game_state["game_over"] = True
            self._game_state["winner"] = "Enemy"
            
        # Check for win condition (example: reach certain score)
        if self._game_state["score"] >= 1000:
            self._game_state["game_over"] = True
            self._game_state["winner"] = "Player"

    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            Dict[str, Any]: A copy of the current game state dictionary.
        """
        return self._game_state.copy()

    def set_state(self, new_state: Dict[str, Any]) -> None:
        """
        Set the game state to a new value.
        
        Args:
            new_state: A dictionary containing the new game state values.
        """
        self._game_state.update(new_state)
        self._validate_state()

    def reset(self) -> None:
        """
        Reset the game state to initial values.
        
        This method restores the game state to its default values,
        effectively starting a new game.
        """
        self._game_state = {
            "score": 0,
            "health": 100,
            "level": 1,
            "game_over": False,
            "winner": None
        }