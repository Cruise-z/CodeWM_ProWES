"""
Score tracking for the Brick Breaker game.

This module defines the Score class which manages the player's score
and determines win/loss conditions based on the game progress.
"""

class Score:
    """
    Represents the score in the Brick Breaker game.
    
    The score tracks points earned by destroying bricks and can determine
    if the player has won or lost the game.
    """

    def __init__(self) -> None:
        """Initialize a new Score instance with zero points."""
        self.points: int = 0

    def update(self, points: int) -> None:
        """
        Update the score by adding the specified points.
        
        Args:
            points: The number of points to add to the current score
        """
        self.points += points

    def get_points(self) -> int:
        """
        Get the current score.
        
        Returns:
            The current score as an integer
        """
        return self.points