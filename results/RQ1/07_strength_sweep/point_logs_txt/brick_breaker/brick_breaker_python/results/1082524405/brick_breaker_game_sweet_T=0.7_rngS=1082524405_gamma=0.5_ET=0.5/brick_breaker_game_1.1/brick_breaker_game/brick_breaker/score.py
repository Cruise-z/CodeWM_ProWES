"""
Score tracking for the Brick Breaker game.

This module defines the Score class which handles the game's scoring system
and win/loss conditions.
"""

class Score:
    """
    Represents the score in the Brick Breaker game.
    
    The score tracks points earned by destroying bricks and can determine
    game win/loss conditions.
    """

    def __init__(self) -> None:
        """Initialize a new Score instance."""
        self._value = 0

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
        Update the score by adding points.
        
        Args:
            points: Number of points to add to the score
        """
        self._value += points

    def reset(self) -> None:
        """Reset the score to zero."""
        self._value = 0

    def is_winner(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """
        Check if the player has won the game.
        
        Args:
            bricks_destroyed: Number of bricks destroyed so far
            total_bricks: Total number of bricks in the game
            
        Returns:
            True if all bricks have been destroyed, False otherwise
        """
        return bricks_destroyed >= total_bricks

    def is_loser(self, lives: int) -> bool:
        """
        Check if the player has lost the game.
        
        Args:
            lives: Current number of lives remaining
            
        Returns:
            True if no lives remain, False otherwise
        """
        return lives <= 0