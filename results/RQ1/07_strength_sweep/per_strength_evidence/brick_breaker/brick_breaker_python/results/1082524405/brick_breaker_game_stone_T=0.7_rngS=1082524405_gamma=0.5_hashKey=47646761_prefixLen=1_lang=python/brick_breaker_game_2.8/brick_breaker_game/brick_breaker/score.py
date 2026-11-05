"""
Score implementation for the Brick Breaker game.

This module defines the Score class which handles the player's score
tracking and win/loss conditions.
"""

from typing import Optional


class Score:
    """
    Represents the score in the Brick Breaker game.
    
    Tracks the player's score and determines game win/lose conditions.
    """

    def __init__(self, initial_points: int = 0):
        """
        Initialize the Score with starting points.
        
        Args:
            initial_points: Initial score value (default: 0)
        """
        self._points = initial_points
        self._max_points = 0

    @property
    def points(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: Current score value
        """
        return self._points

    @property
    def max_points(self) -> int:
        """
        Get the maximum possible points.
        
        Returns:
            int: Maximum points that can be achieved
        """
        return self._max_points

    def update(self, points: int) -> None:
        """
        Update the score by adding points.
        
        Args:
            points: Points to add to the current score
        """
        self._points += points

    def set_max_points(self, max_points: int) -> None:
        """
        Set the maximum possible points for the game.
        
        Args:
            max_points: Maximum points value
        """
        self._max_points = max_points

    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        Returns:
            bool: True if all bricks have been destroyed, False otherwise
        """
        return self._points >= self._max_points

    def is_lose(self) -> bool:
        """
        Check if the player has lost the game.
        
        Returns:
            bool: True if the ball has fallen below the paddle, False otherwise
        """
        # This would typically depend on game state, but we'll keep it simple
        # In a full implementation, this might check if lives are depleted
        return False  # Placeholder for future implementation