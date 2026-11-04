"""
Score tracking for the Brick Breaker game.

This module defines the Score class which handles the player's score
and win/loss conditions.
"""

class Score:
    """
    Represents the player's score in the Brick Breaker game.
    
    Tracks the current score and provides methods to update it.
    """

    def __init__(self, initial_value: int = 0) -> None:
        """
        Initialize the score tracker.
        
        Args:
            initial_value: Starting score value (default: 0)
        """
        self.value = initial_value

    def update(self, points: int) -> None:
        """
        Update the score by adding points.
        
        Args:
            points: Number of points to add to the current score
        """
        self.value += points