"""Score management and win/loss conditions for the brick breaker game."""

from typing import Optional


class Score:
    """Manages the player's score and game outcome conditions."""

    def __init__(self, initial_value: int = 0):
        """Initialize the score.

        Args:
            initial_value: Starting score value (default: 0).
        """
        self._value = initial_value

    @property
    def value(self) -> int:
        """Get the current score value.

        Returns:
            int: Current score.
        """
        return self._value

    def update(self, points: int) -> None:
        """Update the score by adding points.

        Args:
            points: Points to add to the current score.
        """
        self._value += points

    def is_game_over(self, lives: int) -> bool:
        """Check if the game is over based on remaining lives.

        Args:
            lives: Number of remaining lives.

        Returns:
            bool: True if game is over (no lives left), False otherwise.
        """
        return lives <= 0

    def is_win(self, destroyed_bricks: int, total_bricks: int) -> bool:
        """Check if the player has won by destroying all bricks.

        Args:
            destroyed_bricks: Number of bricks that have been destroyed.
            total_bricks: Total number of bricks in the game.

        Returns:
            bool: True if all bricks are destroyed, False otherwise.
        """
        return destroyed_bricks >= total_bricks