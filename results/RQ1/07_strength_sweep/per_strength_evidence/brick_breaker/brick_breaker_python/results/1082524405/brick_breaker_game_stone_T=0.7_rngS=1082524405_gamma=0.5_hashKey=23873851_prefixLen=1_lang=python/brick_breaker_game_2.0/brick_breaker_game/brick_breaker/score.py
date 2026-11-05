"""
Score tracking for the Brick Breaker game.

This module defines the Score class which handles scoring logic
including updating scores and determining win/loss conditions.
"""

class Score:
    """
    Represents the score in the Brick Breaker game.
    
    The score tracks the player's points and can determine if the player has won.
    """

    def __init__(self, initial_value: int = 0) -> None:
        """
        Initialize a new Score instance.
        
        Args:
            initial_value: Initial score value (default: 0)
        """
        self.value: int = initial_value

    def update(self, points: int) -> None:
        """
        Update the score by adding points.
        
        Args:
            points: Number of points to add to the current score
        """
        self.value += points

    def is_winner(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """
        Determine if the player has won the game.
        
        A player wins when all bricks have been destroyed.
        
        Args:
            bricks_destroyed: Number of bricks that have been destroyed
            total_bricks: Total number of bricks in the game
            
        Returns:
            True if all bricks have been destroyed, False otherwise
        """
        return bricks_destroyed >= total_bricks