"""
Score tracking and game end conditions for the Brick Breaker game.

This module defines the Score class which handles scoring logic
and determines win/loss conditions.
"""

from typing import Optional


class Score:
    """
    Represents the score tracking system in the Brick Breaker game.
    
    This class manages the player's score and determines game end conditions
    such as winning or losing.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize the score tracker with an optional initial score.
        
        Args:
            initial_score (int): The starting score (default: 0).
        """
        self._score = initial_score
        self._max_score = 0

    @property
    def value(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score.
        """
        return self._score

    @property
    def max_score(self) -> int:
        """
        Get the maximum possible score.
        
        Returns:
            int: The maximum possible score.
        """
        return self._max_score

    def update(self, points: int) -> None:
        """
        Update the score by adding points.
        
        Args:
            points (int): Points to add to the current score.
        """
        self._score += points
        self._max_score = max(self._max_score, self._score)

    def is_win(self, total_bricks: int, destroyed_bricks: int) -> bool:
        """
        Check if the player has won the game.
        
        Args:
            total_bricks (int): Total number of bricks in the game.
            destroyed_bricks (int): Number of bricks that have been destroyed.
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise.
        """
        return destroyed_bricks >= total_bricks

    def is_loss(self, ball_y_position: float, screen_height: int) -> bool:
        """
        Check if the player has lost the game.
        
        Args:
            ball_y_position (float): Current Y position of the ball.
            screen_height (int): Height of the game screen.
            
        Returns:
            bool: True if the ball has gone below the screen, False otherwise.
        """
        return ball_y_position >= screen_height