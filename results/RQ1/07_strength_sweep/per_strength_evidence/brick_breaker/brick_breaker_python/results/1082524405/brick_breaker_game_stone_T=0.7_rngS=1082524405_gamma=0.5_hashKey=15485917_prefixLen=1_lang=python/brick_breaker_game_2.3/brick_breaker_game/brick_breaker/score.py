"""
Score tracking for the brick breaker game.

This module defines the Score class which handles the player's score
and win/loss conditions.
"""

class Score:
    """
    Represents the score in the brick breaker game.
    
    The score tracks the player's points and determines when the game
    has been won or lost.
    """

    def __init__(self) -> None:
        """Initialize a new Score instance."""
        self.value = 0

    def update(self, points: int) -> None:
        """
        Update the score by adding the specified points.
        
        Args:
            points: Points to add to the current score
        """
        self.value += points