"""
Score tracking for the brick breaker game.

This module defines the Score class which manages the player's score
and determines win/loss conditions.
"""

class Score:
    """
    Represents the score in the brick breaker game.
    
    The score tracks points earned by destroying bricks and
    determines when the player has won or lost.
    """

    def __init__(self) -> None:
        """Initialize a new score tracker."""
        self._value: int = 0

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
        # This implementation assumes that each brick gives 1 point
        # and that the game is won when all bricks are destroyed
        return self._value >= total_bricks

    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.
        
        For this simple implementation, loss condition is not defined,
        but this method could be extended to check for lives or ball loss.
        
        Returns:
            False for this basic implementation
        """
        # Basic implementation - no loss condition
        return False