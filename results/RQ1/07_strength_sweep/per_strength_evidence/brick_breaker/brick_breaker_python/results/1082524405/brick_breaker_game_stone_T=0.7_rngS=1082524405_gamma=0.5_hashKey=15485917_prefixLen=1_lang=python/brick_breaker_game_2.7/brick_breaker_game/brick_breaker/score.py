"""Score tracking and game end conditions for the brick breaker game."""

from typing import Optional


class Score:
    """Tracks the player's score and determines game end conditions."""

    def __init__(self, initial_value: int = 0) -> None:
        """Initialize the score tracker.

        Args:
            initial_value: The initial score value.
        """
        self._value = initial_value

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

    def is_game_over(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """Determine if the game is over based on brick destruction.

        Args:
            bricks_destroyed: The number of bricks that have been destroyed.
            total_bricks: The total number of bricks in the game.

        Returns:
            True if all bricks have been destroyed, False otherwise.
        """
        return bricks_destroyed >= total_bricks

    def is_win(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """Determine if the player has won the game.

        Args:
            bricks_destroyed: The number of bricks that have been destroyed.
            total_bricks: The total number of bricks in the game.

        Returns:
            True if all bricks have been destroyed, False otherwise.
        """
        return self.is_game_over(bricks_destroyed, total_bricks)