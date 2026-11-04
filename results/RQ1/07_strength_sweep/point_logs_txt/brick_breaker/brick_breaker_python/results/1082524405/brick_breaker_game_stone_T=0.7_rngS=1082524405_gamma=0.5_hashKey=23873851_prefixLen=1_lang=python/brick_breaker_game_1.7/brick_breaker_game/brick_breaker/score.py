"""Score tracking and win/loss rules for the Brick Breaker game."""

from typing import Optional


class Score:
    """Tracks the player's score and determines game outcome."""

    def __init__(self, initial_points: int = 0) -> None:
        """Initialize the score tracker.

        Args:
            initial_points: Starting score value (default: 0)
        """
        self.points = initial_points

    def update(self, points: int) -> None:
        """Update the score by adding points.

        Args:
            points: Points to add to the current score
        """
        self.points += points

    def get_score(self) -> int:
        """Get the current score.

        Returns:
            Current score value
        """
        return self.points

    def is_winner(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """Determine if the player has won the game.

        Args:
            bricks_destroyed: Number of bricks destroyed
            total_bricks: Total number of bricks in the game

        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return bricks_destroyed >= total_bricks

    def is_loser(self, lives: int) -> bool:
        """Determine if the player has lost the game.

        Args:
            lives: Remaining lives of the player

        Returns:
            True if no lives remain, False otherwise
        """
        return lives <= 0