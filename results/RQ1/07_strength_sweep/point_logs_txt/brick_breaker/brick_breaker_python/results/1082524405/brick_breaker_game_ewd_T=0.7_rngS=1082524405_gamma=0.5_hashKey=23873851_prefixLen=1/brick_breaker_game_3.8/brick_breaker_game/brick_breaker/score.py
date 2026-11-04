"""Score tracking and win/loss conditions for the Brick Breaker game."""

from typing import Optional


class Score:
    """Tracks the player's score and determines game end conditions."""

    def __init__(self, initial_score: int = 0) -> None:
        """Initialize the score tracker.

        Args:
            initial_score: Starting score value.
        """
        self._score = initial_score

    @property
    def value(self) -> int:
        """Get the current score.

        Returns:
            The current score value.
        """
        return self._score

    def update(self, points: int) -> None:
        """Update the score by adding points.

        Args:
            points: Points to add to the current score.
        """
        self._score += points

    def is_win(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """Determine if the player has won the game.

        Args:
            bricks_destroyed: Number of bricks destroyed so far.
            total_bricks: Total number of bricks in the game.

        Returns:
            True if all bricks have been destroyed, False otherwise.
        """
        return bricks_destroyed >= total_bricks

    def is_loss(self, lives: int) -> bool:
        """Determine if the player has lost the game.

        Args:
            lives: Current number of lives remaining.

        Returns:
            True if no lives remain, False otherwise.
        """
        return lives <= 0