"""
Score tracking and game outcome logic for the brick breaker game.

This module implements the Score class which handles score accumulation,
win/loss conditions, and game state management based on scoring.
"""

from typing import Optional


class Score:
    """Tracks the player's score and determines game outcomes."""

    def __init__(self, initial_value: int = 0) -> None:
        """
        Initialize the score tracker.

        Args:
            initial_value: Starting score value (default: 0)
        """
        self._value = initial_value

    @property
    def value(self) -> int:
        """
        Get the current score value.

        Returns:
            int: Current score
        """
        return self._value

    def update(self, points: int) -> None:
        """
        Update the score by adding points.

        Args:
            points: Points to add to the current score
        """
        self._value += points

    def is_winner(self, target_score: Optional[int] = None) -> bool:
        """
        Check if the player has won the game.

        Args:
            target_score: Target score to win (if None, always returns False)

        Returns:
            bool: True if player has reached or exceeded target score, False otherwise
        """
        if target_score is None:
            return False
        return self._value >= target_score

    def is_loser(self, max_lives: int = 3) -> bool:
        """
        Check if the player has lost the game (placeholder for lives system).

        Args:
            max_lives: Maximum number of lives allowed (default: 3)

        Returns:
            bool: False for this implementation as lives are not tracked
        """
        # This implementation doesn't track lives, so player never loses
        # based on lives. This can be extended in future implementations.
        return False