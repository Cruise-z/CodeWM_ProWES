"""Score tracking and game outcome rules for the Brick Breaker game."""

from typing import Optional


class Score:
    """Tracks the player's score and determines game outcomes."""

    def __init__(self) -> None:
        """Initialize the score tracker."""
        self._value: int = 0

    @property
    def value(self) -> int:
        """Get the current score value.

        Returns:
            The current score
        """
        return self._value

    def update(self, points: int) -> None:
        """Update the score by adding points.

        Args:
            points: Points to add to the current score
        """
        self._value += points

    def is_win(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """Determine if the player has won the game.

        Args:
            bricks_destroyed: Number of bricks destroyed
            total_bricks: Total number of bricks in the game

        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return bricks_destroyed >= total_bricks

    def is_loss(self, lives: int) -> bool:
        """Determine if the player has lost the game.

        Args:
            lives: Current number of lives remaining

        Returns:
            True if no lives remain, False otherwise
        """
        return lives <= 0