"""
Game state update module for the tank battle game.

This module implements the game state management logic,
handling updates to the game's current state based on events.
"""

from typing import Dict, Any


class State:
    """Manages the overall game state and updates it based on events."""

    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up default game state values.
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
        update scores, health, and other game statistics.
        """
        # In a more complex implementation, this would:
        # - Check win/lose conditions
        # - Update scores based on kills
        # - Modify health based on damage
        # - Progress levels
        # - Handle game over states
        
        # For now, we'll just ensure the state remains consistent
        if self._game_state["health"] <= 0:
            self._game_state["game_over"] = True
            self._game_state["winner"] = "Enemy"
        elif self._game_state["score"] >= 1000:
            self._game_state["game_over"] = True
            self._game_state["winner"] = "Player"

    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            A dictionary containing the current game state values.
        """
        return self._game_state.copy()

    def set_state(self, state: Dict[str, Any]) -> None:
        """
        Set the game state to the provided values.
        
        Args:
            state: Dictionary containing new game state values.
        """
        self._game_state.update(state)

    def increment_score(self, points: int) -> None:
        """
        Increment the player's score.
        
        Args:
            points: Number of points to add to the score.
        """
        self._game_state["score"] += points

    def update_health(self, amount: int) -> None:
        """
        Update the player's health.
        
        Args:
            amount: Amount to change health by (positive or negative).
        """
        self._game_state["health"] += amount
        # Ensure health doesn't go below 0
        if self._game_state["health"] < 0:
            self._game_state["health"] = 0

    def next_level(self) -> None:
        """
        Advance to the next game level.
        """
        self._game_state["level"] += 1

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