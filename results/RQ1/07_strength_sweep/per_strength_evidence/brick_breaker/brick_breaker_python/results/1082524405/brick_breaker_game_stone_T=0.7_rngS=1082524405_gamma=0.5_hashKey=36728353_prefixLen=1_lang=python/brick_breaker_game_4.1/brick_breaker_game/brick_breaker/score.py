"""Score management and win/loss conditions for the brick breaker game."""

from typing import List


class Score:
    """Manages the score and win/loss conditions in the brick breaker game."""

    def __init__(self, initial_score: int = 0):
        """Initialize the score manager.

        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        self._max_bricks = 0

    def update(self, points: int) -> None:
        """Update the score with points earned.

        Args:
            points: Points to add to the current score
        """
        self._score += points

    def increment_bricks_destroyed(self) -> None:
        """Increment the count of destroyed bricks."""
        self._bricks_destroyed += 1

    def set_total_bricks(self, total_bricks: int) -> None:
        """Set the total number of bricks in the game.

        Args:
            total_bricks: Total number of bricks in the level
        """
        self._max_bricks = total_bricks

    def get_score(self) -> int:
        """Get the current score.

        Returns:
            Current score value
        """
        return self._score

    def get_bricks_destroyed(self) -> int:
        """Get the number of bricks destroyed.

        Returns:
            Number of bricks destroyed so far
        """
        return self._bricks_destroyed

    def is_winner(self) -> bool:
        """Check if all bricks have been destroyed.

        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= self._max_bricks

    def is_game_over(self) -> bool:
        """Check if the game is over (no more bricks).

        Returns:
            True if the game is over, False otherwise
        """
        return self._bricks_destroyed >= self._max_bricks