"""Score tracking and win/loss conditions for the Brick Breaker game."""

from typing import Optional


class Score:
    """Tracks the player's score and determines game win/loss conditions."""

    def __init__(self, initial_score: int = 0):
        """Initialize the score tracker.

        Args:
            initial_score: The starting score (default: 0).
        """
        self._score = initial_score
        self._max_score = 0

    @property
    def value(self) -> int:
        """Get the current score.

        Returns:
            The current score.
        """
        return self._score

    @property
    def max_score(self) -> int:
        """Get the maximum possible score.

        Returns:
            The maximum possible score.
        """
        return self._max_score

    def update(self, points: int) -> None:
        """Update the score by adding points.

        Args:
            points: Points to add to the current score.
        """
        self._score += points
        self._max_score = max(self._max_score, self._score)

    def is_win(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """Check if the player has won the game.

        Args:
            bricks_destroyed: Number of bricks destroyed so far.
            total_bricks: Total number of bricks in the game.

        Returns:
            True if all bricks are destroyed, False otherwise.
        """
        return bricks_destroyed >= total_bricks

    def is_loss(self, lives: int) -> bool:
        """Check if the player has lost the game.

        Args:
            lives: Current number of lives remaining.

        Returns:
            True if no lives remain, False otherwise.
        """
        return lives <= 0

    def reset(self) -> None:
        """Reset the score to zero."""
        self._score = 0
        self._max_score = 0