"""
Score tracking and game end conditions for the Brick Breaker game.

This module defines the Score class which handles the scoring system,
checking win/lose conditions, and updating the score based on brick destruction.
"""

from typing import List
from .brick import Brick


class Score:
    """Tracks the player's score and game state in the Brick Breaker game."""

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize the score tracker.

        Args:
            initial_score: The starting score (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0

    @property
    def score(self) -> int:
        """
        Get the current score.

        Returns:
            The current score
        """
        return self._score

    @property
    def bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.

        Returns:
            The number of bricks destroyed
        """
        return self._bricks_destroyed

    def update(self, bricks: List[Brick]) -> None:
        """
        Update the score based on destroyed bricks.

        Args:
            bricks: List of all bricks in the game
        """
        # Count destroyed bricks and update score
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        if destroyed_count > self._bricks_destroyed:
            # Award points for each new destroyed brick
            # Assume 10 points per brick
            self._score += (destroyed_count - self._bricks_destroyed) * 10
            self._bricks_destroyed = destroyed_count

    def check_win(self, bricks: List[Brick]) -> bool:
        """
        Check if all bricks have been destroyed.

        Args:
            bricks: List of all bricks in the game

        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return all(brick.destroyed for brick in bricks)

    def check_lose(self, ball_y: float, screen_height: float) -> bool:
        """
        Check if the ball has fallen below the screen (game over condition).

        Args:
            ball_y: Current y-coordinate of the ball
            screen_height: Height of the game screen

        Returns:
            True if the ball has fallen below the screen, False otherwise
        """
        return ball_y > screen_height