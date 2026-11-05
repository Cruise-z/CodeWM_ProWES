"""Score tracking and win/loss conditions for the brick breaker game."""

from typing import List
from brick_breaker.brick import Brick


class Score:
    """Tracks the player's score and determines win/loss conditions."""

    def __init__(self, initial_score: int = 0):
        """Initialize the score tracker.

        Args:
            initial_score: The starting score value.
        """
        self._score = initial_score
        self._bricks_destroyed = 0

    @property
    def value(self) -> int:
        """Get the current score value.

        Returns:
            The current score.
        """
        return self._score

    @property
    def bricks_destroyed(self) -> int:
        """Get the number of bricks destroyed.

        Returns:
            The number of destroyed bricks.
        """
        return self._bricks_destroyed

    def update(self, bricks: List[Brick]) -> None:
        """Update the score based on destroyed bricks.

        Args:
            bricks: List of all bricks in the game.
        """
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        if destroyed_count > self._bricks_destroyed:
            # Award points for each new destroyed brick
            points_earned = (destroyed_count - self._bricks_destroyed) * 10
            self._score += points_earned
            self._bricks_destroyed = destroyed_count

    def check_win_condition(self, bricks: List[Brick]) -> bool:
        """Check if all bricks have been destroyed.

        Args:
            bricks: List of all bricks in the game.

        Returns:
            True if all bricks are destroyed, False otherwise.
        """
        return all(brick.destroyed for brick in bricks)

    def check_loss_condition(self, ball_y_position: float, screen_height: int) -> bool:
        """Check if the ball has fallen below the screen.

        Args:
            ball_y_position: Current y position of the ball.
            screen_height: Height of the game screen.

        Returns:
            True if the ball has fallen below the screen, False otherwise.
        """
        return ball_y_position >= screen_height