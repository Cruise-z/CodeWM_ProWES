"""
Score tracking and game end conditions for the Brick Breaker game.

This module defines the Score class which manages the player's score
and determines win/loss conditions based on brick destruction.
"""

from typing import List
from .brick import Brick


class Score:
    """Manages the game score and win/loss conditions."""

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize the score with an optional starting value.

        Args:
            initial_score: The starting score (default: 0)
        """
        self.value = initial_score

    def update(self, bricks: List[Brick]) -> None:
        """
        Update the score based on destroyed bricks.

        Args:
            bricks: List of all bricks in the game
        """
        # Count destroyed bricks and update score
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        self.value = destroyed_count * 10  # 10 points per brick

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

    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.
        
        For this implementation, loss condition is not defined yet,
        but can be extended to detect when ball falls below paddle.
        
        Returns:
            False by default in this basic implementation
        """
        # Basic implementation - loss condition would typically be
        # when ball goes below paddle, but that requires more game state
        return False