"""
Score tracking and win/loss conditions for the brick breaker game.

This module defines the Score class which handles scoring logic,
checking win/loss conditions, and managing the player's score.
"""

from typing import List
from .brick import Brick


class Score:
    """Tracks the player's score and game status in the brick breaker game."""

    def __init__(self) -> None:
        """Initialize a new Score instance."""
        self.points = 0
        self.bricks_destroyed = 0

    def update(self, bricks: List[Brick]) -> None:
        """
        Update the score based on destroyed bricks.

        Args:
            bricks: List of all bricks in the game
        """
        # Count how many bricks have been destroyed since last update
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        
        # Only update if there are new destroyed bricks
        if destroyed_count > self.bricks_destroyed:
            # Award points for each destroyed brick
            points_earned = (destroyed_count - self.bricks_destroyed) * 10
            self.points += points_earned
            self.bricks_destroyed = destroyed_count

    def check_win(self, bricks: List[Brick]) -> bool:
        """
        Check if all bricks have been destroyed (win condition).

        Args:
            bricks: List of all bricks in the game

        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return all(brick.destroyed for brick in bricks)

    def check_loss(self, bricks: List[Brick]) -> bool:
        """
        Check if the game is lost (no bricks remaining).

        Args:
            bricks: List of all bricks in the game

        Returns:
            True if no bricks remain, False otherwise
        """
        return len(bricks) == 0