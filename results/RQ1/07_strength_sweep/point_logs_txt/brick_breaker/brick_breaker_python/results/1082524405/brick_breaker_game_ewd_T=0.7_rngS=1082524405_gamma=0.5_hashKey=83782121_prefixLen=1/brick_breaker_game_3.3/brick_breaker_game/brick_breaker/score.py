"""
Score tracking and game end conditions for the Brick Breaker game.

This module defines the Score class responsible for managing the player's score
and determining win/loss conditions based on brick destruction.
"""

from typing import Union


class Score:
    """Represents the score tracking system in the Brick Breaker game."""

    def __init__(self, initial_value: int = 0) -> None:
        """
        Initialize a new Score instance.

        Args:
            initial_value: Initial score value (default: 0)
        """
        self._value = initial_value

    @property
    def value(self) -> int:
        """
        Get the current score value.

        Returns:
            Current score value
        """
        return self._value

    def update(self, points: Union[int, float]) -> None:
        """
        Update the score by adding points.

        Args:
            points: Points to add to the score
        """
        self._value += int(points)

    def is_game_won(self, total_bricks: int, destroyed_bricks: int) -> bool:
        """
        Check if the game has been won.

        A game is won when all bricks have been destroyed.

        Args:
            total_bricks: Total number of bricks in the game
            destroyed_bricks: Number of bricks that have been destroyed

        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return destroyed_bricks >= total_bricks

    def is_game_lost(self, ball_lives: int) -> bool:
        """
        Check if the game has been lost.

        A game is lost when the ball has no lives remaining.

        Args:
            ball_lives: Number of lives remaining for the ball

        Returns:
            True if no lives remain, False otherwise
        """
        return ball_lives <= 0