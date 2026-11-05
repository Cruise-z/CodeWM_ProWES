"""
Score tracking for the brick breaker game.

This module defines the Score class which handles the game's scoring system
and win/loss conditions.
"""

class Score:
    """
    Represents the score in the brick breaker game.
    
    The score tracks the player's points and determines game win/loss conditions.
    """

    def __init__(self, initial_value: int = 0) -> None:
        """
        Initialize the score.
        
        Args:
            initial_value: The initial score value (default: 0).
        """
        self.value = initial_value

    def update(self, points: int) -> None:
        """
        Update the score by adding points.
        
        Args:
            points: The number of points to add to the score.
        """
        self.value += points

    def get_value(self) -> int:
        """
        Get the current score value.
        
        Returns:
            The current score value.
        """
        return self.value