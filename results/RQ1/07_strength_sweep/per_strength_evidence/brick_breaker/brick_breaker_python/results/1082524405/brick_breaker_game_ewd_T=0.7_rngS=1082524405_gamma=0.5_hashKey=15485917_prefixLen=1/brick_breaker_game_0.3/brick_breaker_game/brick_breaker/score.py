"""
Score tracking and win/loss conditions for the Brick Breaker game.

This module provides the Score class which manages the player's score
and determines game win/loss conditions based on brick destruction.
"""

from typing import List
from .brick import Brick


class Score:
    """
    Manages the player's score and game win/loss conditions.
    
    This class tracks points earned from destroying bricks and checks
    whether the player has won or lost the game.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score (int): Starting score, defaults to 0
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        
    def update(self, bricks: List[Brick]) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks (List[Brick]): List of all bricks in the game
        """
        # Count destroyed bricks and update score
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        if destroyed_count > self._bricks_destroyed:
            # Award points for newly destroyed bricks
            points_earned = (destroyed_count - self._bricks_destroyed) * 10
            self._score += points_earned
            self._bricks_destroyed = destroyed_count
            
    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score
        """
        return self._score
        
    def is_game_won(self, bricks: List[Brick]) -> bool:
        """
        Check if the game has been won.
        
        A game is won when all bricks have been destroyed.
        
        Args:
            bricks (List[Brick]): List of all bricks in the game
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return all(brick.destroyed for brick in bricks)
        
    def is_game_lost(self, ball_y: float, screen_height: float) -> bool:
        """
        Check if the game has been lost.
        
        A game is lost when the ball falls below the screen.
        
        Args:
            ball_y (float): Current y-coordinate of the ball
            screen_height (float): Height of the game screen
            
        Returns:
            bool: True if the ball has fallen below the screen, False otherwise
        """
        return ball_y > screen_height