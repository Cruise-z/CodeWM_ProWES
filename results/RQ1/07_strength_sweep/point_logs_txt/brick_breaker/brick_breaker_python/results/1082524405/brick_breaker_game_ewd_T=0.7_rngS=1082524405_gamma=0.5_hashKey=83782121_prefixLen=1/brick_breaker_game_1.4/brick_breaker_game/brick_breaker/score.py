"""
Score tracking and win/loss conditions for the Brick Breaker game.

This module defines the Score class which manages the player's score
and determines win/loss conditions based on brick destruction.
"""

from typing import List
from .brick import Brick


class Score:
    """Manages the player's score and game end conditions."""

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize the score tracker.

        Args:
            initial_score: The starting score (default: 0)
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

    def check_win_condition(self, bricks: List[Brick]) -> bool:
        """
        Check if all bricks have been destroyed (win condition).

        Args:
            bricks: List of all bricks in the game

        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return all(brick.destroyed for brick in bricks)

    def check_loss_condition(self, bricks: List[Brick]) -> bool:
        """
        Check if the game is lost (currently unused in this implementation).
        
        This method could be extended to check if the ball is lost,
        but for now it always returns False.

        Args:
            bricks: List of all bricks in the game

        Returns:
            Always False in current implementation
        """
        # In a more complex game, this might check if the ball is lost
        # For now, we don't have a loss condition
        return False