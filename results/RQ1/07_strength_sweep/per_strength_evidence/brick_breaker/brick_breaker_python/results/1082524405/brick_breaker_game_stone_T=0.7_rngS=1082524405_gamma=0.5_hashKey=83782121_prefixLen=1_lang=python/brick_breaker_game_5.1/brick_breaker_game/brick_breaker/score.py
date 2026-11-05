"""
Score management implementation for the Brick Breaker game.

This module defines the Score class responsible for tracking and updating
the player's score throughout the game.
"""

class Score:
    """Represents the score in the Brick Breaker game."""

    def __init__(self) -> None:
        """
        Initialize a new Score instance.
        
        The score starts at zero.
        """
        self.value = 0

    def update(self, points: int) -> None:
        """
        Update the score by adding points.
        
        Args:
            points: Number of points to add to the current score
        """
        self.value += points

    def get_value(self) -> int:
        """
        Get the current score value.
        
        Returns:
            The current score value
        """
        return self.value