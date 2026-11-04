"""
Score tracking and win/loss conditions for the brick breaker game.

This module defines the Score class which handles scoring logic
and determines when the player wins or loses the game.
"""

class Score:
    """
    Represents the score in the brick breaker game.
    
    Keeps track of the player's points and determines game end conditions.
    """

    def __init__(self, initial_points: int = 0):
        """
        Initialize a new Score instance.
        
        Args:
            initial_points: Starting score value (default: 0)
        """
        self.points = initial_points

    def update(self, points: int) -> None:
        """
        Update the score by adding points.
        
        Args:
            points: Points to add to the current score
        """
        self.points += points

    def is_win(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """
        Check if the player has won the game.
        
        A player wins when all bricks have been destroyed.
        
        Args:
            bricks_destroyed: Number of bricks that have been destroyed
            total_bricks: Total number of bricks in the game
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return bricks_destroyed >= total_bricks

    def is_loss(self, balls_remaining: int) -> bool:
        """
        Check if the player has lost the game.
        
        A player loses when they run out of balls.
        
        Args:
            balls_remaining: Number of balls remaining
            
        Returns:
            bool: True if no balls remain, False otherwise
        """
        return balls_remaining <= 0