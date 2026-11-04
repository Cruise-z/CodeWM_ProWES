"""Score tracking and win/loss conditions for the Brick Breaker game."""

import pygame
from typing import List


class Score:
    """Tracks the player's score and determines game end conditions."""

    def __init__(self, initial_score: int = 0):
        """Initialize the score tracker.

        Args:
            initial_score: Starting score value
        """
        self._score = initial_score
        self._bricks_destroyed = 0

    def update(self, bricks: List['Brick']) -> None:
        """Update the score based on destroyed bricks.

        Args:
            bricks: List of all bricks in the game
        """
        # Count destroyed bricks
        destroyed_count = sum(1 for brick in bricks if brick.is_destroyed())
        
        # Update score if new bricks were destroyed
        if destroyed_count > self._bricks_destroyed:
            self._score += (destroyed_count - self._bricks_destroyed) * 10
            self._bricks_destroyed = destroyed_count

    def get_score(self) -> int:
        """Get the current score.

        Returns:
            int: Current score
        """
        return self._score

    def is_win(self, bricks: List['Brick']) -> bool:
        """Check if all bricks have been destroyed.

        Args:
            bricks: List of all bricks in the game

        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return all(brick.is_destroyed() for brick in bricks)

    def is_loss(self, ball_y: float, screen_height: float) -> bool:
        """Check if the ball has fallen below the screen.

        Args:
            ball_y: Current y position of the ball
            screen_height: Height of the game screen

        Returns:
            bool: True if the ball has fallen below the screen, False otherwise
        """
        return ball_y > screen_height