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
            count: Total number of bricks.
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

        This is a placeholder method that can be extended for game over conditions.

        Returns:
            Always returns False for now.
        """
        # Placeholder for loss conditions (e.g., ball falling off screen)
        return False

    def reset(self) -> None:
        """Reset the score and brick counts."""
        self._score = 0
        self._bricks_destroyed = 0