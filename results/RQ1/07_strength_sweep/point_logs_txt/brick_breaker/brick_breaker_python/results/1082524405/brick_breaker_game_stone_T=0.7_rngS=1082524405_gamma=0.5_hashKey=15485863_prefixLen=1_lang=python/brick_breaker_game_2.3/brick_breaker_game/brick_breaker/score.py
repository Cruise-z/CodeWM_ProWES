"""
Score tracking and win/loss conditions for the brick breaker game.

This module defines the Score class which handles the scoring system
and determines win/loss conditions based on brick destruction.
"""

from typing import List
from .brick import Brick


class Score:
    """Tracks the player's score and game status in the brick breaker game."""

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize the score tracker.

        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0

    @property
    def value(self) -> int:
        """
        Get the current score value.

        Returns:
            Current score
        """
        return self._score

    @property
    def bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.

        Returns:
            Number of destroyed bricks
        """
        return self._bricks_destroyed

    def update(self, bricks: List[Brick]) -> None:
        """
        Update the score based on destroyed bricks.

        Args:
            bricks: List of all bricks in the game
        """
        # Count destroyed bricks
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        
        # Update if there are new destroyed bricks
        if destroyed_count > self._bricks_destroyed:
            # Award points for each destroyed brick
            points_earned = (destroyed_count - self._bricks_destroyed) * 10
            self._score += points_earned
            self._bricks_destroyed = destroyed_count

    def is_win(self, bricks: List[Brick]) -> bool:
        """
        Check if all bricks have been destroyed (win condition).

        Args:
            bricks: List of all bricks in the game

        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return all(brick.destroyed for brick in bricks)

    def is_loss(self) -> bool:
        """
        Check if the game is lost (no lives remaining).
        
        Note: In this simplified version, we don't track lives,
        so this always returns False.
        
        Returns:
            False in this implementation
        """
        # Simplified implementation - no lives tracking
        return False