"""
Score tracking and win/loss conditions for the brick breaker game.

This module defines the Score class which handles the scoring system
and determines game over conditions based on bricks destroyed and lives.
"""

from typing import Optional


class Score:
    """Tracks the player's score and game state in the brick breaker game."""

    def __init__(self, initial_value: int = 0) -> None:
        """
        Initialize the score tracker.

        Args:
            initial_value: Starting score value (default: 0)
        """
        self._value = initial_value
        self._lives = 3

    @property
    def value(self) -> int:
        """
        Get the current score value.

        Returns:
            Current score value
        """
        return self._value

    @property
    def lives(self) -> int:
        """
        Get the remaining lives.

        Returns:
            Remaining lives
        """
        return self._lives

    def update(self, points: int) -> None:
        """
        Update the score by adding points.

        Args:
            points: Points to add to the current score
        """
        self._value += points

    def lose_life(self) -> None:
        """
        Decrease the player's lives by one.
        """
        self._lives -= 1

    def has_lives_left(self) -> bool:
        """
        Check if the player still has lives remaining.

        Returns:
            True if player has lives left, False otherwise
        """
        return self._lives > 0

    def is_game_won(self, total_bricks: int, destroyed_bricks: int) -> bool:
        """
        Check if the game has been won.

        Args:
            total_bricks: Total number of bricks in the game
            destroyed_bricks: Number of bricks that have been destroyed

        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return destroyed_bricks >= total_bricks

    def reset(self) -> None:
        """
        Reset the score and lives to their initial values.
        """
        self._value = 0
        self._lives = 3