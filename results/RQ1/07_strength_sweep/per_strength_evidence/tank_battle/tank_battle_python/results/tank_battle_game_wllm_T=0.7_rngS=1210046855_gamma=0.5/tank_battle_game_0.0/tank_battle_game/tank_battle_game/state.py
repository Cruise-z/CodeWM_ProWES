"""
Game state update module for the tank battle game.

This module implements the State class which handles updating
the game state based on events and conditions.
"""

from typing import Dict, Any, Optional


class State:
    """Handles updating and managing the game state."""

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
        score updates, health changes, level progression, and game end conditions.
        """
        # In a more complex implementation, this would check for win/lose conditions
        # update scores, health, etc. For now, we'll just ensure the state exists
        pass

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
            new_state: New game state data to replace current state.
        """
        self._game_data = new_state.copy()

    def increment_score(self, points: int) -> None:
        """
        Increment the game score by specified points.
        
        Args:
            points: Number of points to add to the score.
        """
        self._game_data["score"] += points

    def update_health(self, change: int) -> None:
        """
        Update the player's health.
        
        Args:
            change: Amount to change health by (positive or negative).
        """
        self._game_data["health"] += change
        # Ensure health doesn't go below zero
        if self._game_data["health"] < 0:
            self._game_data["health"] = 0

    def next_level(self) -> None:
        """
        Advance to the next game level.
        """
        self._game_data["level"] += 1

    def set_game_over(self, game_over: bool) -> None:
        """
        Set the game over status.
        
        Args:
            game_over: True if game is over, False otherwise.
        """
        self._game_data["game_over"] = game_over

    def set_winner(self, winner: Optional[str]) -> None:
        """
        Set the game winner.
        
        Args:
            winner: Name or identifier of the winning player/team, or None if no winner.
        """
        self._game_data["winner"] = winner