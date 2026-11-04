"""
Score tracking for the brick breaker game.

This module defines the Score class which handles the player's score,
including updating points and determining win/loss conditions.
"""

class Score:
    """
    Represents the score in the brick breaker game.
    
    The score tracks the player's points and provides methods to update
    the score and check game end conditions.
    """

    def __init__(self) -> None:
        """
        Initialize a new Score instance.
        
        Sets the initial score to zero.
        """
        self.points: int = 0

    def update(self, points: int) -> None:
        """
        Update the score by adding the specified points.
        
        Args:
            points: The number of points to add to the current score
        """
        self.points += points