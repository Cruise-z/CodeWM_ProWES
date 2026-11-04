"""
Score tracking for the Brick Breaker game.

This module defines the Score class which manages the player's score
and determines win/loss conditions.
"""

class Score:
    """
    Represents the score in the Brick Breaker game.
    
    The score tracks points earned by destroying bricks and can determine
    if the player has won or lost the game.
    """

    def __init__(self) -> None:
        """Initialize a new Score instance with zero points."""
        self._value: int = 0

    @property
    def value(self) -> int:
        """
        Get the current score value.
        
        Returns:
            The current score as an integer
        """
        return self._value

    def update(self, points: int) -> None:
        """
        Update the score by adding the specified points.
        
        Args:
            points: The number of points to add to the score
        """
        self._value += points

    def is_win(self, total_bricks: int) -> bool:
        """
        Check if the player has won the game.
        
        A player wins when all bricks have been destroyed.
        
        Args:
            total_bricks: The total number of bricks in the game
            
        Returns:
            True if all bricks have been destroyed, False otherwise
        """
        # This implementation assumes that each brick gives 1 point
        # and that the player wins when all bricks are destroyed
        return self._value >= total_bricks

    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.
        
        In this simple implementation, the player loses if the ball
        falls below the paddle (not implemented here).
        This method could be extended to check for ball loss conditions.
        
        Returns:
            Always returns False in this basic implementation
        """
        # Basic implementation - could be expanded to check for ball loss
        return False