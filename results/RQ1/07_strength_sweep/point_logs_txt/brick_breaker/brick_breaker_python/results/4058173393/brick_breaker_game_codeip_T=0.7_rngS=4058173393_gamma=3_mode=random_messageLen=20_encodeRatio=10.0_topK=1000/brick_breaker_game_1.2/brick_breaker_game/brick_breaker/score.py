"""Score tracking and win/loss conditions for the brick breaker game."""

from typing import Optional


class Score:
    """Tracks the player's score and determines game win/loss conditions."""

    def __init__(self, initial_score: int = 0):
        """Initialize the score tracker.

        Args:
            initial_score: The starting score value.
        """
        self._score = initial_score
        self._max_bricks = 0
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
            Number of bricks destroyed.
        """
        return self._bricks_destroyed

    @property
    def max_bricks(self) -> int:
        """Get the total number of bricks in the game.

        Returns:
            Total number of bricks.
        """
        return self._max_bricks

    def set_total_bricks(self, count: int) -> None:
        """Set the total number of bricks in the game.

        Args:
            count: The total number of bricks.
        """
        self._max_bricks = count

    def update(self, points: int = 10) -> None:
        """Update the score by adding points.

        Args:
            points: Points to add to the score (default is 10).
        """
        self._score += points

    def increment_destroyed(self) -> None:
        """Increment the count of destroyed bricks."""
        self._bricks_destroyed += 1

    def is_win(self) -> bool:
        """Check if the player has won the game.

        Returns:
            True if all bricks have been destroyed, False otherwise.
        """
        return self._bricks_destroyed >= self._max_bricks

    def is_loss(self) -> bool:
        """Check if the player has lost the game.

        This would typically be checked when the ball falls below the paddle.

        Returns:
            False by default since loss condition is not handled here.
        """
        # Loss condition would be handled elsewhere in the game loop
        # This method is included for completeness and symmetry
        return False