"""
Score tracking for the brick breaker game.

This module defines the Score class which manages the player's score
and determines win/loss conditions.
"""

from typing import Optional


class Score:
    """
    Represents the score in the brick breaker game.
    
    The score tracks points earned by destroying bricks and
    can determine if the player has won the game.
    """

    def __init__(self) -> None:
        """Initialize the score to zero."""
        self._points: int = 0

    @property
    def points(self) -> int:
        """
        Get the current score.
        
        Returns:
            The current score as an integer
        """
        return self._points

    def update(self, points: int) -> None:
        """
        Update the score by adding the specified points.
        
        Args:
            points: Points to add to the current score
        """
        if points < 0:
            raise ValueError("Points added must be non-negative")
        self._points += points

    def reset(self) -> None:
        """Reset the score to zero."""
        self._points = 0

    def is_winner(self, total_bricks: int) -> bool:
        """
        Check if the player has won the game.
        
        A player wins when all bricks have been destroyed.
        
        Args:
            total_bricks: Total number of bricks in the game
            
        Returns:
            True if all bricks have been destroyed, False otherwise
        """
        # This implementation assumes that the score is incremented
        # for each brick destroyed, so we compare against total bricks
        # This may need adjustment depending on exact game rules
        return self._points >= total_bricks * 10  # Assuming 10 points per brick