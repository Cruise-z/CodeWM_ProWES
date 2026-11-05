"""
Score tracking and win/loss conditions for the brick breaker game.

This module defines the Score class which handles the scoring system
and determines game win/loss conditions.
"""

from typing import Union


class Score:
    """Tracks the player's score and manages win/loss conditions."""

    def __init__(self) -> None:
        """Initialize the score tracker with zero points."""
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
            points: Points to add to the current score
        """
        self._value += points

    def is_win(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """
        Check if the player has won the game.
        
        A win occurs when all bricks have been destroyed.
        
        Args:
            bricks_destroyed: Number of bricks that have been destroyed
            total_bricks: Total number of bricks in the level
            
        Returns:
            True if all bricks have been destroyed, False otherwise
        """
        return bricks_destroyed >= total_bricks

    def is_loss(self, ball_y_position: int, screen_height: int) -> bool:
        """
        Check if the player has lost the game.
        
        A loss occurs when the ball falls below the screen.
        
        Args:
            ball_y_position: Current y-position of the ball
            screen_height: Height of the game screen
            
        Returns:
            True if the ball has fallen below the screen, False otherwise
        """
        return ball_y_position > screen_height