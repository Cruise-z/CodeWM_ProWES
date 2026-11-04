"""
Score tracking for the Brick Breaker game.

This module defines the Score class which handles the game's scoring system
and win/loss conditions.
"""

class Score:
    """
    Represents the score in the Brick Breaker game.
    
    The score tracks points earned by destroying bricks and determines
    the game's win/loss state.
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

    def is_win(self, total_bricks: int) -> bool:
        """
        Check if the player has won the game.
        
        Args:
            total_bricks: Total number of bricks in the game
            
        Returns:
            True if all bricks have been destroyed, False otherwise
        """
        # This is a simplified win condition - in a full implementation,
        # this might check against a target score or remaining bricks
        return self._value >= total_bricks * 10  # Assume 10 points per brick

    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.
        
        Returns:
            Always returns False for this basic implementation
        """
        # In a full implementation, this might check if lives are exhausted
        # or if the ball has gone past the paddle
        return False