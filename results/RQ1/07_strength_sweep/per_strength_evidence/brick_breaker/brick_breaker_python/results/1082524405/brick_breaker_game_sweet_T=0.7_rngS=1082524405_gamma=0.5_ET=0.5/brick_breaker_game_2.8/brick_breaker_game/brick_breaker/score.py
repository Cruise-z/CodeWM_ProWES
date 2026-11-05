"""
Score and win/loss rules for the Brick Breaker game.

This module contains the Score class which manages the player's score
and determines win/loss conditions based on the game state.
"""

from typing import List
from .brick import Brick


class Score:
    """Manages the player's score and game end conditions."""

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
            The current score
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

        Args:
            bricks: List of all bricks in the game

        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return all(brick.destroyed for brick in bricks)

    def is_loss(self, bricks: List[Brick]) -> bool:
        """
        Check if the player has lost the game.

        Args:
            bricks: List of all bricks in the game

        Returns:
            True if no bricks remain, False otherwise
        """
        return len(bricks) == 0