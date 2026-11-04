"""
Score tracking for the Brick Breaker game.

This module defines the Score class which manages the player's score
and determines win/loss conditions.
"""

class Score:
    """Manages the score and game state for the Brick Breaker game."""

    def __init__(self) -> None:
        """Initialize the score tracker."""
        self.value = 0

    def update(self, points: int) -> None:
        """
        Update the score by adding points.

        Args:
            points: Number of points to add to the score
        """
        self.value += points

    def get_value(self) -> int:
        """
        Get the current score value.

        Returns:
            The current score
        """
        return self.value

    def is_win(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """
        Check if the player has won the game.

        Args:
            bricks_destroyed: Number of bricks destroyed
            total_bricks: Total number of bricks in the game

        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return bricks_destroyed >= total_bricks

    def is_loss(self, balls_lost: int, max_balls: int) -> bool:
        """
        Check if the player has lost the game.

        Args:
            balls_lost: Number of balls lost
            max_balls: Maximum allowed balls

        Returns:
            True if all balls are lost, False otherwise
        """
        return balls_lost >= max_balls