"""Score tracking and win/loss conditions for the brick breaker game."""

from typing import Optional


class Score:
    """Tracks the player's score and determines game win/loss conditions."""

    def __init__(self, initial_points: int = 0):
        """Initialize the score tracker.

        Args:
            initial_points: Starting points for the game
        """
        self._points = initial_points

    @property
    def points(self) -> int:
        """Get the current score.

        Returns:
            Current points
        """
        return self._points

    def update(self, points: int) -> None:
        """Update the score by adding points.

        Args:
            points: Points to add to the current score
        """
        self._points += points

    def reset(self) -> None:
        """Reset the score to zero."""
        self._points = 0

    def is_winner(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """Check if the player has won the game.

        Args:
            bricks_destroyed: Number of bricks destroyed
            total_bricks: Total number of bricks in the game

        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return bricks_destroyed >= total_bricks

    def is_game_over(self, lives: int) -> bool:
        """Check if the game is over due to lack of lives.

        Args:
            lives: Current number of lives remaining

        Returns:
            True if no lives remain, False otherwise
        """
        return lives <= 0