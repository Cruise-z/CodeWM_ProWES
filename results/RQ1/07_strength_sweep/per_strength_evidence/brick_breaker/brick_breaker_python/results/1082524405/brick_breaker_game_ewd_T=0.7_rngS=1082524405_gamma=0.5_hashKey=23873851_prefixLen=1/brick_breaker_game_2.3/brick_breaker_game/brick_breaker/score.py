"""Score tracking and win/loss conditions for the Brick Breaker game."""

import pygame
from typing import Tuple


class Score:
    """Tracks the player's score and determines game end conditions."""

    def __init__(self, initial_score: int = 0) -> None:
        """Initialize the score tracker.

        Args:
            initial_score: The starting score for the game.
        """
        self._score = initial_score
        self._bricks_destroyed = 0

    @property
    def value(self) -> int:
        """Get the current score.

        Returns:
            int: The current score.
        """
        return self._score

    @property
    def bricks_destroyed(self) -> int:
        """Get the number of bricks destroyed.

        Returns:
            int: The number of bricks destroyed.
        """
        return self._bricks_destroyed

    def update(self, bricks: Tuple['Brick', ...]) -> None:
        """Update the score based on destroyed bricks.

        Args:
            bricks: Tuple of all bricks in the game.
        """
        # Count destroyed bricks
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        
        # Update score if new bricks were destroyed
        if destroyed_count > self._bricks_destroyed:
            # Simple scoring: 10 points per brick
            self._score += (destroyed_count - self._bricks_destroyed) * 10
            self._bricks_destroyed = destroyed_count

    def is_win(self, total_bricks: int) -> bool:
        """Check if the player has won the game.

        Args:
            total_bricks: Total number of bricks in the game.

        Returns:
            bool: True if all bricks are destroyed, False otherwise.
        """
        return self._bricks_destroyed >= total_bricks

    def is_loss(self, ball_y: float, screen_height: float) -> bool:
        """Check if the player has lost the game.

        Args:
            ball_y: Current Y position of the ball.
            screen_height: Height of the game screen.

        Returns:
            bool: True if the ball has fallen below the screen, False otherwise.
        """
        return ball_y > screen_height