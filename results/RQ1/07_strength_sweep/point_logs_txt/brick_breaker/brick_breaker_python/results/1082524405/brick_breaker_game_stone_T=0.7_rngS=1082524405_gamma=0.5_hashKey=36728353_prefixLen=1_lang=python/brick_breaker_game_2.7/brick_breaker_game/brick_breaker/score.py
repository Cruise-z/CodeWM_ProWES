"""Score tracking and win/loss conditions for the brick breaker game."""

from typing import List


class Score:
    """Tracks the player's score and determines game win/loss conditions."""

    def __init__(self, initial_score: int = 0):
        """Initialize the score tracker.

        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        self._total_bricks = 0

    def update(self, points: int) -> None:
        """Add points to the current score.

        Args:
            points: Number of points to add
        """
        self._score += points

    def get_score(self) -> int:
        """Get the current score.

        Returns:
            Current score value
        """
        return self._score

    def increment_bricks_destroyed(self) -> None:
        """Increment the count of destroyed bricks."""
        self._bricks_destroyed += 1

    def set_total_bricks(self, total: int) -> None:
        """Set the total number of bricks in the game.

        Args:
            total: Total number of bricks
        """
        self._total_bricks = total

    def is_winner(self) -> bool:
        """Check if all bricks have been destroyed.

        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= self._total_bricks

    def is_game_over(self) -> bool:
        """Check if the game is over (no more bricks).

        Returns:
            True if no bricks remain, False otherwise
        """
        return self._bricks_destroyed >= self._total_bricks