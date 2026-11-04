"""
Score tracking and game end conditions for the Brick Breaker game.

This module defines the Score class which handles the scoring system
and determines win/lose conditions based on brick destruction.
"""

from typing import List
from .brick import Brick


class Score:
    """Tracks the player's score and game state in the Brick Breaker game."""

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize the score tracker.

        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score

    @property
    def value(self) -> int:
        """
        Get the current score.

        Returns:
            The current score value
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
        self._score = destroyed_count * 10

    def is_win(self, bricks: List[Brick]) -> bool:
        """
        Check if the player has won the game.

        A win occurs when all bricks have been destroyed.

        Args:
            bricks: List of all bricks in the game

        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return all(brick.destroyed for brick in bricks)

    def is_loss(self, bricks: List[Brick]) -> bool:
        """
        Check if the player has lost the game.

        A loss occurs when no bricks remain but the game hasn't been won yet.
        This is a placeholder for future implementation of lives/loss conditions.

        Args:
            bricks: List of all bricks in the game

        Returns:
            Always returns False in this simplified version
        """
        # In a more complete implementation, this might check for lives or ball loss
        # For now, we only check win condition
        return False