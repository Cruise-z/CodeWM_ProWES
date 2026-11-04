"""
Score management implementation for the Brick Breaker game.

This module defines the Score class responsible for tracking and updating
the player's score throughout the game.
"""

class Score:
    """Represents the score in the Brick Breaker game."""

    def __init__(self, initial_value: int = 0) -> None:
        """
        Initialize a new Score instance.

        Args:
            initial_value: The initial score value (default: 0)
        """
        self.value = initial_value

    def update(self, points: int) -> None:
        """
        Update the score by adding points.

        Args:
            points: The number of points to add to the score
        """
        self.value += points

    def get_value(self) -> int:
        """
        Get the current score value.

        Returns:
            The current score value
        """
        return self.value

    def reset(self) -> None:
        """
        Reset the score to zero.
        """
        self.value = 0