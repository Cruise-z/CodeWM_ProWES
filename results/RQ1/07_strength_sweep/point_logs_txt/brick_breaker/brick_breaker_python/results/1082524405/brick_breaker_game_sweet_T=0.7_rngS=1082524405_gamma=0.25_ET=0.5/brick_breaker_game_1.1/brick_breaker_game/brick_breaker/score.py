"""
Score tracking logic for the Brick Breaker game.

This module defines the Score class which manages the player's score
and determines win/loss conditions based on destroyed bricks.
"""

class Score:
    """Manages the score and game state for the Brick Breaker game."""

    def __init__(self) -> None:
        """Initialize a new Score instance."""
        self.points = 0
        self.bricks_destroyed = 0
        self.total_bricks = 0

    def update(self, points: int) -> None:
        """
        Update the score by adding points for a destroyed brick.

        Args:
            points: The number of points to add to the score.
        """
        self.points += points
        self.bricks_destroyed += 1

    def set_total_bricks(self, count: int) -> None:
        """
        Set the total number of bricks in the game.

        Args:
            count: The total number of bricks.
        """
        self.total_bricks = count

    def is_win(self) -> bool:
        """
        Check if the player has won the game.

        Returns:
            True if all bricks have been destroyed, False otherwise.
        """
        return self.bricks_destroyed >= self.total_bricks

    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.

        Returns:
            Always returns False for this implementation as there's no lives system.
        """
        return False