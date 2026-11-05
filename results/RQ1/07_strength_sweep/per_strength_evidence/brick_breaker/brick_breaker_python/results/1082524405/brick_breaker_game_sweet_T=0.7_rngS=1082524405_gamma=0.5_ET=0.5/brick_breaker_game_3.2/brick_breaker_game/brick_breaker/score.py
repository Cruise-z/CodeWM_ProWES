"""
Score and win/loss rules for the Brick Breaker game.

This module handles the scoring system and determines game win/loss conditions.
"""

from typing import List
from .brick import Brick


class Score:
    """Manages the score and game state in the Brick Breaker game."""

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize the score manager.

        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0

    def update(self, bricks: List[Brick]) -> None:
        """
        Update the score based on destroyed bricks.

        Args:
            bricks: List of all bricks in the game
        """
        destroyed_count = sum(1 for brick in bricks if brick.is_destroyed())
        if destroyed_count > self._bricks_destroyed:
            self._score += (destroyed_count - self._bricks_destroyed) * 10
            self._bricks_destroyed = destroyed_count

    def get_score(self) -> int:
        """
        Get the current score.

        Returns:
            Current score value
        """
        return self._score

    def is_game_won(self, bricks: List[Brick]) -> bool:
        """
        Check if all bricks have been destroyed (game won).

        Args:
            bricks: List of all bricks in the game

        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return all(brick.is_destroyed() for brick in bricks)

    def is_game_lost(self, ball_y: float, screen_height: int) -> bool:
        """
        Check if the ball has fallen below the screen (game lost).

        Args:
            ball_y: Y-coordinate of the ball
            screen_height: Height of the game screen

        Returns:
            True if ball is below screen, False otherwise
        """
        return ball_y > screen_height