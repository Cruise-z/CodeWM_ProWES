"""
Score tracking for the Brick Breaker game.

This module defines the Score class which handles the player's score
and win/loss conditions.
"""

class Score:
    """
    Represents the score in the Brick Breaker game.
    
    The score tracks points earned by destroying bricks and determines
    win/loss conditions.
    """

    def __init__(self) -> None:
        """Initialize a new Score instance."""
        self._value = 0
        
    @property
    def value(self) -> int:
        """
        Get the current score value.
        
        Returns:
            The current score
        """
        return self._value
        
    def update(self, points: int) -> None:
        """
        Update the score by adding points.
        
        Args:
            points: Points to add to the score
        """
        self._value += points
        
    def reset(self) -> None:
        """Reset the score to zero."""
        self._value = 0
        
    def is_win(self, total_bricks: int) -> bool:
        """
        Check if the player has won the game.
        
        Args:
            total_bricks: Total number of bricks in the game
            
        Returns:
            True if all bricks have been destroyed, False otherwise
        """
        return self._value >= total_bricks * 10  # Assuming 10 points per brick