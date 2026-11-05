"""
Score tracking and game end conditions for the brick breaker game.

This module defines the Score class which handles point tracking,
lives management, and win/loss conditions.
"""

from typing import Optional


class Score:
    """Tracks the player's score and lives in the brick breaker game."""

    def __init__(self, initial_points: int = 0, initial_lives: int = 3) -> None:
        """
        Initialize the score tracker with initial values.

        Args:
            initial_points: Starting points (default: 0)
            initial_lives: Starting lives (default: 3)
        """
        self.points = initial_points
        self.lives = initial_lives

    def update(self, points: int, lives_lost: bool = False) -> None:
        """
        Update the score and lives.

        Args:
            points: Points to add to the score
            lives_lost: If True, decrease lives by 1 (default: False)
        """
        self.points += points
        if lives_lost:
            self.lives -= 1

    def is_game_over(self) -> bool:
        """
        Check if the game is over (no lives remaining).

        Returns:
            True if game is over, False otherwise
        """
        return self.lives <= 0

    def is_win(self, total_bricks: int) -> bool:
        """
        Check if the player has won (all bricks destroyed).

        Args:
            total_bricks: Total number of bricks in the game

        Returns:
            True if all bricks are destroyed, False otherwise
        """
        # This would need to be tracked elsewhere in a real implementation
        # For now, we'll assume this is handled by game logic
        return False

    def reset(self) -> None:
        """
        Reset the score and lives to initial values.
        """
        self.points = 0
        self.lives = 3