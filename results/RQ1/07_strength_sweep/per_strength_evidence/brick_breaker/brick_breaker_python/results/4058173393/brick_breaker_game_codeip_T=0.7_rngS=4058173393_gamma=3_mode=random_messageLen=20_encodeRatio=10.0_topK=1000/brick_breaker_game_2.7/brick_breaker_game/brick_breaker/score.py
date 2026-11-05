"""Score tracking and win/loss conditions for the Brick Breaker game."""

from typing import List
from brick_breaker.brick import Brick


class Score:
    """Tracks the player's score and determines game win/loss conditions."""

    def __init__(self, initial_score: int = 0):
        """Initialize the score tracker.

        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0

    def update(self, bricks: List[Brick]) -> None:
        """Update the score based on destroyed bricks.

        Args:
            bricks: List of all bricks in the game
        """
        destroyed_count = sum(1 for brick in bricks if brick.is_destroyed())
        if destroyed_count > self._bricks_destroyed:
            # Award points for each new destroyed brick
            points_earned = (destroyed_count - self._bricks_destroyed) * 10
            self._score += points_earned
            self._bricks_destroyed = destroyed_count

    def get_score(self) -> int:
        """Get the current score.

        Returns:
            int: Current score value
        """
        return self._score

    def is_win(self, bricks: List[Brick]) -> bool:
        """Check if all bricks have been destroyed (win condition).

        Args:
            bricks: List of all bricks in the game

        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return all(brick.is_destroyed() for brick in bricks)

    def is_loss(self, ball_y: float, screen_height: int) -> bool:
        """Check if the ball has fallen below the screen (loss condition).

        Args:
            ball_y: Current y-coordinate of the ball
            screen_height: Height of the game screen

        Returns:
            bool: True if ball has fallen below screen, False otherwise
        """
        return ball_y >= screen_height