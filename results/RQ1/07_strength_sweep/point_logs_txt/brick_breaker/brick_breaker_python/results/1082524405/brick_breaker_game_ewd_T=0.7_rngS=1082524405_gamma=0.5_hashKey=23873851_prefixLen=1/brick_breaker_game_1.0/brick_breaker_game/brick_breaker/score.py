"""
Score tracking and win/loss conditions for the Brick Breaker game.

This module contains the Score class which manages the player's score
and determines game end conditions.
"""

from typing import List


class Score:
    """
    Manages the score and game end conditions for the Brick Breaker game.
    
    Tracks points earned by destroying bricks and checks for win/loss conditions.
    """

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize the score tracker.
        
        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0

    @property
    def value(self) -> int:
        """
        Get the current score.
        
        Returns:
            Current score value
        """
        return self._score

    @property
    def bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.
        
        Returns:
            Number of bricks destroyed
        """
        return self._bricks_destroyed

    def update(self, points: int = 10) -> None:
        """
        Update the score by adding points.
        
        Args:
            points: Points to add to the score (default: 10)
        """
        self._score += points
        self._bricks_destroyed += 1

    def is_win(self, total_bricks: int) -> bool:
        """
        Check if the player has won the game.
        
        A win occurs when all bricks have been destroyed.
        
        Args:
            total_bricks: Total number of bricks in the game
            
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= total_bricks

    def is_loss(self, ball_y: float, screen_height: int) -> bool:
        """
        Check if the player has lost the game.
        
        A loss occurs when the ball falls below the screen.
        
        Args:
            ball_y: Current y-coordinate of the ball
            screen_height: Height of the game screen
            
        Returns:
            True if the ball has fallen below the screen, False otherwise
        """
        return ball_y >= screen_height