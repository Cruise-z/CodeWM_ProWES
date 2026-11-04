"""Score tracking and win/loss conditions for the brick breaker game."""

from typing import Optional


class Score:
    """Tracks the player's score in the brick breaker game."""

    def __init__(self) -> None:
        """Initialize the score to zero."""
        self._value: int = 0

    @property
    def value(self) -> int:
        """Get the current score value.

        Returns:
            The current score.
        """
        return self._value

    def update(self, points: int) -> None:
        """Update the score by adding points.

        Args:
            points: The number of points to add to the score.
        """
        self._value += points

    def reset(self) -> None:
        """Reset the score to zero."""
        self._value = 0

    def is_win(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """Check if the player has won the game.

        Args:
            bricks_destroyed: The number of bricks that have been destroyed.
            total_bricks: The total number of bricks in the game.

        Returns:
            True if all bricks have been destroyed, False otherwise.
        """
        return bricks_destroyed >= total_bricks

    def is_loss(self, bricks_remaining: int, lives: int) -> bool:
        """Check if the player has lost the game.

        Args:
            bricks_remaining: The number of bricks remaining.
            lives: The number of lives the player has left.

        Returns:
            True if no lives remain and bricks are still present, False otherwise.
        """
        return lives <= 0 and bricks_remaining > 0