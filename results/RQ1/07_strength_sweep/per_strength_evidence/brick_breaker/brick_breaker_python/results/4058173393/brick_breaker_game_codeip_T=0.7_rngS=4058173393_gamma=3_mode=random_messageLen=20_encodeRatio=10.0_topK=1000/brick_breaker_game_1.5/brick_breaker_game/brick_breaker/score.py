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
    def max_bricks(self) -> int:
        """Get the maximum number of bricks in the game.

        Returns:
            The total number of bricks.
        """
        return self._max_bricks

    @property
    def bricks_destroyed(self) -> int:
        """Get the number of bricks that have been destroyed.

        Returns:
            The count of destroyed bricks.
        """
        return self._bricks_destroyed

    def set_total_bricks(self, count: int) -> None:
        """Set the total number of bricks in the game.

        Args:
            count: The total number of bricks.
        """
        self._max_bricks = count
        self._bricks_destroyed = 0

    def update(self, points: int = 10) -> None:
        """Update the score by adding points.

        Args:
            points: The number of points to add to the score.
        """
        self._score += points
        self._bricks_destroyed += 1

    def is_win(self) -> bool:
        """Check if the player has won the game.

        Returns:
            True if all bricks have been destroyed, False otherwise.
        """
        return self._bricks_destroyed >= self._max_bricks

    def is_loss(self) -> bool:
        """Check if the player has lost the game.

        Returns:
            Always returns False for this implementation.
            A more complex implementation might check if the ball is lost.
        """
        # In a more complete implementation, this could check if the ball is lost
        # For now, we assume the game continues until all bricks are destroyed
        return False