"""
Score tracking and win/loss conditions for the brick breaker game.

This module defines the Score class which manages the player's score
and determines win/loss conditions based on destroyed bricks.
"""

from typing import Optional


class Score:
    """
    Represents the score in the brick breaker game.
    
    The score tracks points earned by destroying bricks and determines
    when the player has won the game.
    """

    def __init__(self) -> None:
        """Initialize the score to zero."""
        self.points = 0
        self._bricks_destroyed = 0
        self._total_bricks = 0

    def update(self, points: int) -> None:
        """
        Update the score by adding points.
        
        Args:
            points: Points to add to the current score
        """
        self.points += points

    def increment_bricks_destroyed(self) -> None:
        """
        Increment the count of destroyed bricks.
        
        This method should be called whenever a brick is destroyed.
        """
        self._bricks_destroyed += 1

    def set_total_bricks(self, count: int) -> None:
        """
        Set the total number of bricks in the game.
        
        Args:
            count: Total number of bricks in the level
        """
        self._total_bricks = count

    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        The player wins when all bricks have been destroyed.
        
        Returns:
            True if all bricks have been destroyed, False otherwise
        """
        return self._total_bricks > 0 and self._bricks_destroyed >= self._total_bricks

    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.
        
        Currently, this is a placeholder as loss conditions are handled
        elsewhere in the game loop (e.g., ball falling below paddle).
        
        Returns:
            Always returns False for now
        """
        return False