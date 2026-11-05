"""
Score tracking and game end conditions for the Brick Breaker game.

This module handles the scoring system and determines when the game is won or lost.
"""

from typing import Optional


class Score:
    """Tracks the player's score and game state in the Brick Breaker game."""

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize the score tracker.

        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._game_won = False
        self._game_lost = False

    @property
    def value(self) -> int:
        """
        Get the current score.

        Returns:
            Current score value
        """
        return self._score

    @property
    def game_won(self) -> bool:
        """
        Check if the game has been won.

        Returns:
            True if game is won, False otherwise
        """
        return self._game_won

    @property
    def game_lost(self) -> bool:
        """
        Check if the game has been lost.

        Returns:
            True if game is lost, False otherwise
        """
        return self._game_lost

    def update(self, points: int = 10) -> None:
        """
        Update the score by adding points.

        Args:
            points: Points to add to the score (default: 10)
        """
        self._score += points

    def set_game_won(self) -> None:
        """Mark the game as won."""
        self._game_won = True

    def set_game_lost(self) -> None:
        """Mark the game as lost."""
        self._game_lost = True

    def reset(self) -> None:
        """Reset the score and game state."""
        self._score = 0
        self._game_won = False
        self._game_lost = False