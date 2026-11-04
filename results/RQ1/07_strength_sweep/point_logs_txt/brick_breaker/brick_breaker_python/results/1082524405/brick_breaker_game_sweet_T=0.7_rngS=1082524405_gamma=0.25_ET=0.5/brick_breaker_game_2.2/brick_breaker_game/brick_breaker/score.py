"""
Score tracking logic for the Brick Breaker game.

This module provides the Score class to manage the player's score
and determine game win/loss conditions.
"""

class Score:
    """
    Represents the score in the Brick Breaker game.
    
    Tracks the player's score and provides methods to update it.
    """

    def __init__(self, initial_value: int = 0) -> None:
        """
        Initialize the score with an optional initial value.
        
        Args:
            initial_value: The starting score value (default: 0)
        """
        self.value = initial_value

    def update(self, points: int) -> None:
        """
        Update the score by adding points.
        
        Args:
            points: Number of points to add to the current score
        """
        self.value += points