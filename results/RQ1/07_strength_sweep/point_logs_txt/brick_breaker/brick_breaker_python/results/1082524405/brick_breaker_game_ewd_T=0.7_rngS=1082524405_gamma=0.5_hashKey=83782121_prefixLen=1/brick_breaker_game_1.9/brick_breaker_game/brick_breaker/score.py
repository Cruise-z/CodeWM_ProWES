"""
Score tracking and win/loss conditions for the Brick Breaker game.

This module defines the Score class which manages the player's score
and determines game end conditions.
"""

from typing import List
from .brick import Brick


class Score:
    """Manages the scoring system and win/loss conditions for the game."""

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize the score with an optional starting value.

        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score

    @property
    def value(self) -> int:
        """
        Get the current score value.

        Returns:
            Current score as an integer
        """
        return self._score

    def update(self, bricks: List[Brick]) -> None:
        """
        Update the score based on destroyed bricks.

        Args:
            bricks: List of all bricks in the game
        """
        # Count destroyed bricks and update score
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        self._score = destroyed_count * 10  # 10 points per brick

    def is_game_won(self, bricks: List[Brick]) -> bool:
        """
        Check if the game has been won.

        Args:
            bricks: List of all bricks in the game

        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return all(brick.destroyed for brick in bricks)

    def reset(self) -> None:
        """
        Reset the score to zero.
        """
        self._score = 0