"""
Score tracking and game end conditions for the Brick Breaker game.

This module handles the scoring system and determines when the game
should end based on win/lose conditions.
"""

from typing import List
from .brick import Brick


class Score:
    """
    Tracks the player's score and game state in the Brick Breaker game.
    
    This class manages the score calculation and determines whether
    the player has won or lost the game.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize the score tracker.
        
        Args:
            initial_score (int): Starting score for the game (default: 0).
        """
        self._score = initial_score
        self._bricks_destroyed = 0

    @property
    def value(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score.
        """
        return self._score

    @property
    def bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.
        
        Returns:
            int: Number of bricks that have been destroyed.
        """
        return self._bricks_destroyed

    def update(self, bricks: List[Brick]) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks (List[Brick]): List of all bricks in the game.
        """
        # Count destroyed bricks
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        
        # Update score only if new bricks were destroyed
        if destroyed_count > self._bricks_destroyed:
            # Each destroyed brick gives 10 points
            self._score += (destroyed_count - self._bricks_destroyed) * 10
            self._bricks_destroyed = destroyed_count

    def is_game_won(self, total_bricks: int) -> bool:
        """
        Check if the player has won the game.
        
        A player wins when all bricks are destroyed.
        
        Args:
            total_bricks (int): Total number of bricks in the game.
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise.
        """
        return self._bricks_destroyed >= total_bricks

    def is_game_lost(self, ball_y: float, screen_height: float) -> bool:
        """
        Check if the player has lost the game.
        
        A player loses when the ball falls below the screen.
        
        Args:
            ball_y (float): Current y-coordinate of the ball.
            screen_height (float): Height of the game screen.
            
        Returns:
            bool: True if the ball has fallen below the screen, False otherwise.
        """
        return ball_y > screen_height