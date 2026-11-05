"""
Score tracking logic for the brick breaker game.

This module defines the Score class which manages the player's score
and determines win/loss conditions based on the game state.
"""

class Score:
    """Manages the score and win/loss conditions in the brick breaker game."""

    def __init__(self) -> None:
        """Initialize a new Score instance."""
        self.points = 0

    def update(self, points: int) -> None:
        """
        Update the score by adding the specified points.

        Args:
            points: The number of points to add to the current score.
        """
        self.points += points

    def get_points(self) -> int:
        """
        Get the current score.

        Returns:
            The current score as an integer.
        """
        return self.points