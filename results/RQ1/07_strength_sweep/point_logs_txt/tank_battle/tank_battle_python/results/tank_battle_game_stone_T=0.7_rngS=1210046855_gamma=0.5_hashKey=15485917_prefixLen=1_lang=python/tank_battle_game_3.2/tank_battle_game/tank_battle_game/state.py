"""
Game state management module for the tank battle game.

This module implements the game state update logic, tracking game progress
and determining when the game should end.
"""

from typing import Optional


class State:
    """Manages the overall game state and determines game progression."""

    def __init__(self) -> None:
        """Initialize the game state with default values."""
        self._game_over: bool = False
        self._score: int = 0
        self._round_number: int = 1

    def initialize(self) -> None:
        """
        Initialize the game state at the beginning of a new game.
        
        Resets game over flag, score, and round number.
        """
        self._game_over = False
        self._score = 0
        self._round_number = 1

    def update(self) -> None:
        """
        Update the game state during each frame of the game loop.
        
        This method would typically handle score updates, round progression,
        or other state changes that occur each frame.
        """
        # In a more complex game, this might increment score or update round info
        # For this simplified implementation, we'll just ensure the state is updated
        pass

    def is_game_over(self) -> bool:
        """
        Check if the game has ended.
        
        Returns:
            bool: True if the game is over, False otherwise.
        """
        return self._game_over

    def set_game_over(self, game_over: bool) -> None:
        """
        Set the game over state.
        
        Args:
            game_over: Boolean indicating whether the game should end.
        """
        self._game_over = game_over

    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            int: The current score.
        """
        return self._score

    def increment_score(self, points: int) -> None:
        """
        Increment the game score by the specified amount.
        
        Args:
            points: The number of points to add to the score.
        """
        self._score += points

    def get_round_number(self) -> int:
        """
        Get the current round number.
        
        Returns:
            int: The current round number.
        """
        return self._round_number

    def next_round(self) -> None:
        """
        Advance to the next round.
        """
        self._round_number += 1