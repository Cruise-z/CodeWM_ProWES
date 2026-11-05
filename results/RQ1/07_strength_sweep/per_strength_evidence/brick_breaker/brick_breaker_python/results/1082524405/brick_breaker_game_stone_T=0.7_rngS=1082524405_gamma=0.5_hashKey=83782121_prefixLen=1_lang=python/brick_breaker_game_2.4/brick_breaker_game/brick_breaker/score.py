"""
Score tracking and win/loss conditions for the Brick Breaker game.

This module manages the player's score and determines game end conditions
such as winning when all bricks are destroyed or losing when the ball is missed.
"""

from typing import List
from .brick import Brick


class Score:
    """
    Manages the scoring system and game end conditions for the Brick Breaker game.
    
    This class tracks the player's score and determines when the game should end
    based on whether all bricks are destroyed or the ball is missed.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score: The starting score (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0

    def update(self, bricks: List[Brick]) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks: List of all bricks in the game
        """
        # Count destroyed bricks and update score
        destroyed_count = sum(1 for brick in bricks if brick.is_destroyed())
        self._bricks_destroyed = destroyed_count
        self._score = destroyed_count * 10  # 10 points per brick

    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score
        """
        return self._score

    def get_bricks_destroyed(self) -> int:
        """
        Get the number of bricks that have been destroyed.
        
        Returns:
            int: Number of destroyed bricks
        """
        return self._bricks_destroyed

    def is_game_won(self, total_bricks: int) -> bool:
        """
        Check if the game has been won.
        
        A game is won when all bricks are destroyed.
        
        Args:
            total_bricks: Total number of bricks in the game
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= total_bricks

    def is_game_lost(self, ball_y_position: float, screen_height: float) -> bool:
        """
        Check if the game has been lost.
        
        A game is lost when the ball goes below the screen.
        
        Args:
            ball_y_position: Current y-position of the ball
            screen_height: Height of the game screen
            
        Returns:
            bool: True if the ball is below the screen, False otherwise
        """
        return ball_y_position > screen_height