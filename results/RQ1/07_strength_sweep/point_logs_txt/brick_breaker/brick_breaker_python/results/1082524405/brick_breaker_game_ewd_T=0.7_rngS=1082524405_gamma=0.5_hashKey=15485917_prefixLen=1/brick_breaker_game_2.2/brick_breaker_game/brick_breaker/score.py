"""Score tracking and game end conditions for the brick breaker game."""

from typing import Optional


class Score:
    """Tracks the player's score and determines game end conditions."""

    def __init__(self) -> None:
        """Initialize the score tracker with zero points."""
        self._value = 0

    @property
    def value(self) -> int:
        """Get the current score value.

        Returns:
            The current score.
        """
        return self._value

    def update(self, points: int) -> None:
        """Increase the score by the specified number of points.

        Args:
            points: The number of points to add to the score.
        """
        self._value += points

    def is_game_over(self, bricks_remaining: int) -> bool:
        """Determine if the game is over based on remaining bricks.

        Args:
            bricks_remaining: The number of bricks still alive.

        Returns:
            True if the game is over (no bricks left), False otherwise.
        """
        return bricks_remaining <= 0

    def is_win(self, bricks_remaining: int) -> bool:
        """Determine if the player has won the game.

        Args:
            bricks_remaining: The number of bricks still alive.

        Returns:
            True if the player has won (no bricks left), False otherwise.
        """
        return self.is_game_over(bricks_remaining)