"""
Score module for the Brick Breaker game.

This module defines the Score class which handles the player's score
tracking and updating based on brick destructions.
"""

class Score:
    """
    Represents the player's score in the Brick Breaker game.
    
    The score increases when bricks are destroyed by the ball.
    """

    def __init__(self, initial_value: int = 0) -> None:
        """
        Initialize a new score tracker.
        
        Args:
            initial_value: Initial score value (default: 0)
        """
        self._value = initial_value

    @property
    def value(self) -> int:
        """
        Get the current score value.
        
        Returns:
            Current score as an integer
        """
        return self._value

    def update(self, points: int) -> None:
        """
        Update the score by adding points.
        
        Args:
            points: Number of points to add to the current score
        """
        self._value += points