"""
Score tracking and game end conditions for the Brick Breaker game.

This module contains the Score class which manages the player's score
and determines game win/lose conditions.
"""

class Score:
    """
    Manages the player's score and game state in the Brick Breaker game.
    
    The score tracks points earned by destroying bricks and determines
    when the player has won or lost the game.
    """

    def __init__(self) -> None:
        """Initialize a new Score instance with zero points."""
        self.points: int = 0

    def update(self, points: int) -> None:
        """
        Update the score by adding points.
        
        Args:
            points: Number of points to add to the current score
        """
        self.points += points

    def get_points(self) -> int:
        """
        Get the current score.
        
        Returns:
            The current number of points
        """
        return self.points