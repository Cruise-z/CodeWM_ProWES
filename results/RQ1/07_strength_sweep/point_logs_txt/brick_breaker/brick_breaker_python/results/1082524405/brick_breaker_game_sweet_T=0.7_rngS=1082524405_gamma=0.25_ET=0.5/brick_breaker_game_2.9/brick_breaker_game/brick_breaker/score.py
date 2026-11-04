"""
Score tracking logic for the Brick Breaker game.

This module provides the Score class to manage the player's score
and determine game win/loss conditions.
"""

class Score:
    """
    Tracks the player's score in the Brick Breaker game.
    
    The score increases when bricks are destroyed and can be used
    to determine game win/loss conditions.
    """

    def __init__(self) -> None:
        """Initialize the score to zero."""
        self.value = 0

    def update(self, points: int) -> None:
        """
        Update the score by adding points.
        
        Args:
            points: Number of points to add to the current score
        """
        self.value += points

    def is_win(self, total_bricks: int) -> bool:
        """
        Check if the player has won the game.
        
        A player wins when all bricks have been destroyed.
        
        Args:
            total_bricks: Total number of bricks in the game
            
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        # This implementation assumes that each brick destroyed adds 1 point
        # and that the game ends when all bricks are destroyed
        return self.value >= total_bricks

    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.
        
        In this simple implementation, the player loses if the ball falls
        below the paddle (not implemented here as this logic is in game loop).
        
        Returns:
            False by default in this basic implementation
        """
        # This would be extended in a full implementation to check if ball
        # has fallen below the paddle
        return False