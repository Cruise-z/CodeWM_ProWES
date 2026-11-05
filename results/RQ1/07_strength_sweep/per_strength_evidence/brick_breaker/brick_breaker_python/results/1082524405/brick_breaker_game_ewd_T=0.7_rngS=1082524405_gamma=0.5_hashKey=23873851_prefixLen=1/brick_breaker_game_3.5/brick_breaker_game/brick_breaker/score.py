"""Score tracking and win/loss conditions for the Brick Breaker game."""

import pygame
from typing import Tuple


class Score:
    """Tracks the player's score and determines game end conditions."""

    def __init__(self, initial_score: int = 0):
        """Initialize the score tracker.

        Args:
            initial_score: Starting score value.
        """
        self.current_score = initial_score
        self.lives = 3
        self.level = 1
        self.bricks_destroyed = 0

    def update(self, points: int, bricks_destroyed: int = 0) -> None:
        """Update the score and track bricks destroyed.

        Args:
            points: Points to add to the current score.
            bricks_destroyed: Number of bricks destroyed in this update.
        """
        self.current_score += points
        self.bricks_destroyed += bricks_destroyed

    def lose_life(self) -> None:
        """Decrease the player's lives by one."""
        self.lives -= 1

    def next_level(self) -> None:
        """Advance to the next level."""
        self.level += 1

    def is_game_over(self) -> bool:
        """Check if the game is over (no lives left).

        Returns:
            bool: True if game is over, False otherwise.
        """
        return self.lives <= 0

    def is_level_complete(self, total_bricks: int) -> bool:
        """Check if the current level is complete (all bricks destroyed).

        Args:
            total_bricks: Total number of bricks in the level.

        Returns:
            bool: True if level is complete, False otherwise.
        """
        return self.bricks_destroyed >= total_bricks

    def get_score(self) -> int:
        """Get the current score.

        Returns:
            int: Current score value.
        """
        return self.current_score

    def get_lives(self) -> int:
        """Get the remaining lives.

        Returns:
            int: Remaining lives count.
        """
        return self.lives

    def get_level(self) -> int:
        """Get the current level.

        Returns:
            int: Current level number.
        """
        return self.level

    def get_bricks_destroyed(self) -> int:
        """Get the number of bricks destroyed.

        Returns:
            int: Number of bricks destroyed.
        """
        return self.bricks_destroyed