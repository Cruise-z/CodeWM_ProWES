"""
Score tracking and game end conditions for the Brick Breaker game.

This module defines the Score class which handles the scoring system
and determines win/loss conditions based on game progress.
"""

from typing import Optional


class Score:
    """Tracks the player's score and game state in the Brick Breaker game."""

    def __init__(self, initial_value: int = 0) -> None:
        """
        Initialize the Score tracker.

        Args:
            initial_value: Starting score value (default: 0)
        """
        self._value = initial_value

    @property
    def value(self) -> int:
        """
        Get the current score value.

        Returns:
            Current score as an integer
        """
        return self._value

    def update(self, points: int) -> None:
        """
        Update the score by adding points.

        Args:
            points: Points to add to the current score
        """
        self._value += points

    def is_win(self, total_bricks: int, destroyed_bricks: int) -> bool:
        """
        Check if the player has won the game.

        A player wins when all bricks have been destroyed.

        Args:
            total_bricks: Total number of bricks in the game
            destroyed_bricks: Number of bricks that have been destroyed

        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return destroyed_bricks >= total_bricks

    def is_loss(self, lives: int) -> bool:
        """
        Check if the player has lost the game.

        A player loses when they run out of lives.

        Args:
            lives: Current number of lives remaining

        Returns:
            True if no lives remain, False otherwise
        """
        return lives <= 0