"""
Score tracking logic for the brick breaker game.

This module defines the Score class which manages the player's score
and determines win/loss conditions.
"""

class Score:
    """Manages the score and win/loss conditions in the brick breaker game."""

    def __init__(self) -> None:
        """Initialize a new Score instance."""
        self.points = 0

    def update(self, points: int) -> None:
        """
        Update the score by adding points.

        Args:
            points: The number of points to add to the current score.
        """
        self.points += points

    def is_game_over(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """
        Determine if the game is over based on brick destruction.

        Args:
            bricks_destroyed: The number of bricks that have been destroyed.
            total_bricks: The total number of bricks in the game.

        Returns:
            True if all bricks have been destroyed (win condition), False otherwise.
        """
        return bricks_destroyed >= total_bricks

    def is_win(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """
        Determine if the player has won the game.

        Args:
            bricks_destroyed: The number of bricks that have been destroyed.
            total_bricks: The total number of bricks in the game.

        Returns:
            True if all bricks have been destroyed (win condition), False otherwise.
        """
        return self.is_game_over(bricks_destroyed, total_bricks)