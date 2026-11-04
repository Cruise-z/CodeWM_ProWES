"""
Game state update module for the tank battle game.

This module implements the State class which handles updating the game state
based on events and conditions during gameplay.
"""

from typing import Optional


class State:
    """Handles updating the overall game state during gameplay."""

    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up initial game state values.
        """
        self._game_running = True
        self._score = 0
        self._round_number = 1

    def update(self) -> None:
        """
        Update the game state based on current conditions.
        
        This method processes any changes to the game state such as
        score updates, round progression, or game over conditions.
        """
        # In a real implementation, this would update game state variables
        # based on events like hits, misses, or game end conditions
        pass

    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            int: The current score of the game.
        """
        return self._score

    def get_round_number(self) -> int:
        """
        Get the current round number.
        
        Returns:
            int: The current round number.
        """
        return self._round_number

    def is_game_running(self) -> bool:
        """
        Check if the game is currently running.
        
        Returns:
            bool: True if the game is running, False otherwise.
        """
        return self._game_running

    def set_game_running(self, running: bool) -> None:
        """
        Set the game running state.
        
        Args:
            running: Boolean indicating whether the game should continue running
        """
        self._game_running = running

    def increment_score(self, points: int) -> None:
        """
        Increment the game score by specified points.
        
        Args:
            points: Number of points to add to the score
        """
        self._score += points

    def next_round(self) -> None:
        """
        Advance to the next round.
        """
        self._round_number += 1