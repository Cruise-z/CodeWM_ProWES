"""Score tracking and win/loss rules for the Brick Breaker game."""

from typing import List
from .brick import Brick


class Score:
    """Tracks the player's score in the Brick Breaker game."""

    def __init__(self) -> None:
        """Initialize the score tracker."""
        self.value = 0

    def update(self, points: int) -> None:
        """
        Update the score by adding points.

        Args:
            points: The number of points to add to the score
        """
        self.value += points

    def check_win(self, bricks: List[Brick]) -> bool:
        """
        Check if all bricks have been destroyed.

        Args:
            bricks: List of brick objects in the game

        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return all(brick.destroyed for brick in bricks)

    def check_loss(self, ball_y: float, screen_height: float) -> bool:
        """
        Check if the ball has fallen below the screen.

        Args:
            ball_y: Current y-coordinate of the ball
            screen_height: Height of the game screen

        Returns:
            True if the ball has fallen below the screen, False otherwise
        """
        return ball_y > screen_height