"""
Score management for the Brick Breaker game.

This module defines the Score class which handles tracking the player's score
and determining win/lose conditions.
"""

from typing import Optional


class Score:
    """
    Represents the score in the Brick Breaker game.
    
    Tracks the player's score and determines game end conditions.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize the score with an optional initial value.
        
        Args:
            initial_score (int): Starting score value (default: 0).
        """
        self._score = initial_score

    @property
    def value(self) -> int:
        """
        Get the current score value.
        
        Returns:
            int: The current score.
        """
        return self._score

    def update(self, points: int) -> None:
        """
        Update the score by adding points.
        
        Args:
            points (int): Points to add to the current score.
        """
        self._score += points

    def is_win(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """
        Check if the player has won the game.
        
        A player wins when all bricks are destroyed.
        
        Args:
            bricks_destroyed (int): Number of bricks already destroyed.
            total_bricks (int): Total number of bricks in the level.
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise.
        """
        return bricks_destroyed >= total_bricks

    def is_lose(self, ball_y_position: float, screen_height: float) -> bool:
        """
        Check if the player has lost the game.
        
        A player loses when the ball goes below the screen.
        
        Args:
            ball_y_position (float): Current y-position of the ball.
            screen_height (float): Height of the game screen.
            
        Returns:
            bool: True if the ball is below the screen, False otherwise.
        """
        return ball_y_position > screen_height