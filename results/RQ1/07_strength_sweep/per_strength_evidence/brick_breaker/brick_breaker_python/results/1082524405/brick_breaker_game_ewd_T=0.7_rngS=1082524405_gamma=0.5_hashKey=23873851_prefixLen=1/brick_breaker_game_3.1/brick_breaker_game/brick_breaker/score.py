"""Score tracking and win/loss conditions for the Brick Breaker game."""

from typing import Optional


class Score:
    """Tracks the player's score and determines game end conditions."""

    def __init__(self, initial_points: int = 0):
        """Initialize the score tracker.

        Args:
            initial_points: Starting score value (default: 0)
        """
        self._points = initial_points
        self._max_points = 0

    @property
    def points(self) -> int:
        """Get the current score.

        Returns:
            Current score value
        """
        return self._points

    @property
    def max_points(self) -> int:
        """Get the maximum possible score.

        Returns:
            Maximum possible score value
        """
        return self._max_points

    def update(self, points: int) -> None:
        """Add points to the current score.

        Args:
            points: Points to add to the score
        """
        self._points += points
        self._max_points = max(self._max_points, self._points)

    def is_win(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """Check if the player has won the game.

        Args:
            bricks_destroyed: Number of bricks destroyed
            total_bricks: Total number of bricks in the game

        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return bricks_destroyed >= total_bricks

    def is_loss(self, lives: int) -> bool:
        """Check if the player has lost the game.

        Args:
            lives: Current number of lives remaining

        Returns:
            True if no lives remain, False otherwise
        """
        return lives <= 0

    def reset(self) -> None:
        """Reset the score to zero."""
        self._points = 0
        self._max_points = 0