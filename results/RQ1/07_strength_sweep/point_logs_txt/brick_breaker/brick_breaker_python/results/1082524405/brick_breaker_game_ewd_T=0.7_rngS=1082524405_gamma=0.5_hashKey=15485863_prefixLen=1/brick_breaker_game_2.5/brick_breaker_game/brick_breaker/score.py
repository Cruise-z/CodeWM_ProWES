"""
Score tracking and win/loss conditions for the brick breaker game.

This module defines the Score class which handles the scoring system,
checking win/loss conditions, and updating the score based on brick destruction.
"""

from typing import List


class Score:
    """Tracks the player's score and game state in the brick breaker game."""

    def __init__(self, initial_score: int = 0):
        """
        Initialize the score tracker.

        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0

    def update(self, bricks: List['Brick']) -> None:
        """
        Update the score based on destroyed bricks.

        Args:
            bricks: List of all bricks in the game
        """
        destroyed_count = sum(1 for brick in bricks if brick.is_destroyed())
        if destroyed_count > self._bricks_destroyed:
            # Award points for each newly destroyed brick
            points_earned = (destroyed_count - self._bricks_destroyed) * 10
            self._score += points_earned
            self._bricks_destroyed = destroyed_count

    def get_score(self) -> int:
        """
        Get the current score.

        Returns:
            Current score value
        """
        return self._score

    def is_win(self, bricks: List['Brick']) -> bool:
        """
        Check if all bricks have been destroyed (win condition).

        Args:
            bricks: List of all bricks in the game

        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return all(brick.is_destroyed() for brick in bricks)

    def is_loss(self, ball_y: float, screen_height: int) -> bool:
        """
        Check if the ball has passed the bottom of the screen (loss condition).

        Args:
            ball_y: Current y-coordinate of the ball
            screen_height: Height of the game screen

        Returns:
            True if ball has passed the bottom, False otherwise
        """
        return ball_y > screen_height