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

    def update(self, points: int = 10) -> None:
        """Update the score by adding points.

        Args:
            points: Points to add to the current score.
        """
        self._score += points

    def get_score(self) -> int:
        """Get the current score.

        Returns:
            The current score value.
        """
        return self._score

    def set_max_bricks(self, count: int) -> None:
        """Set the total number of bricks in the game.

        Args:
            count: Total number of bricks.
        """
        self._max_bricks = count
        self._bricks_destroyed = 0

    def increment_destroyed_bricks(self) -> None:
        """Increment the count of destroyed bricks."""
        self._bricks_destroyed += 1

    def is_win(self) -> bool:
        """Check if all bricks have been destroyed.

        Returns:
            True if all bricks are destroyed, False otherwise.
        """
        return self._max_bricks > 0 and self._bricks_destroyed >= self._max_bricks

    def is_loss(self) -> bool:
        """Check if the game is lost (no lives remaining).

        Note: This implementation assumes a fixed number of lives,
        which is not currently tracked in this class. This method
        will always return False unless overridden or extended.

        Returns:
            Always returns False in this basic implementation.
        """
        # Basic implementation - in a full game, this would check lives
        return False

    def reset(self) -> None:
        """Reset the score and brick counts."""
        self._score = 0
        self._max_bricks = 0
        self._bricks_destroyed = 0