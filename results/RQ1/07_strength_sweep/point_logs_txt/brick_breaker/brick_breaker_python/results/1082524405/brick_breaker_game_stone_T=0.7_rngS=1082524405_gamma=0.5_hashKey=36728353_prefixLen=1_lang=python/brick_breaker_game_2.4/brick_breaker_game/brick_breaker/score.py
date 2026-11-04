"""Score tracking and win/loss conditions for the brick breaker game."""

from typing import Optional


class Score:
    """Tracks the player's score and determines game win/loss conditions."""

    def __init__(self, initial_value: int = 0):
        """Initialize the score tracker.

        Args:
            initial_value: The initial score value.
        """
        self._value = initial_value

    @property
    def value(self) -> int:
        """Get the current score value.

        Returns:
            int: The current score.
        """
        return self._value

    def update(self, points: int) -> None:
        """Update the score by adding points.

        Args:
            points: Points to add to the current score.
        """
        self._value += points

    def is_win(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """Determine if the player has won the game.

        Args:
            bricks_destroyed: Number of bricks destroyed so far.
            total_bricks: Total number of bricks in the game.

        Returns:
            bool: True if all bricks are destroyed, False otherwise.
        """
        return bricks_destroyed >= total_bricks

    def is_loss(self, lives: int) -> bool:
        """Determine if the player has lost the game.

        Args:
            lives: Current number of lives remaining.

        Returns:
            bool: True if no lives remain, False otherwise.
        """
        return lives <= 0