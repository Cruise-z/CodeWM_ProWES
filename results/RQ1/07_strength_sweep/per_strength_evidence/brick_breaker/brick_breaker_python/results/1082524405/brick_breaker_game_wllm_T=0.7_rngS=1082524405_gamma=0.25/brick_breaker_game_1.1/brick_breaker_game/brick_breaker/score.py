"""
Score tracking for the Brick Breaker game.

This module defines the Score class which manages the player's score
and determines win/loss conditions.
"""

class Score:
    """Manages the player's score in the Brick Breaker game."""

    def __init__(self, initial_points: int = 0) -> None:
        """
        Initialize a new Score instance.

        Args:
            initial_points: Starting score value (default: 0)
        """
        self.points = initial_points

    def update(self, points: int) -> None:
        """
        Update the score by adding points.

        Args:
            points: Points to add to the current score
        """
        self.points += points

    def get_points(self) -> int:
        """
        Get the current score.

        Returns:
            The current score value
        """
        return self.points

    def is_win(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """
        Check if the player has won the game.

        Args:
            bricks_destroyed: Number of bricks already destroyed
            total_bricks: Total number of bricks in the game

        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return bricks_destroyed >= total_bricks

    def is_loss(self, bricks_remaining: int, max_lives: int, lives: int) -> bool:
        """
        Check if the player has lost the game.

        Args:
            bricks_remaining: Number of bricks remaining
            max_lives: Maximum number of lives allowed
            lives: Current number of lives

        Returns:
            True if player has no lives left, False otherwise
        """
        return lives <= 0