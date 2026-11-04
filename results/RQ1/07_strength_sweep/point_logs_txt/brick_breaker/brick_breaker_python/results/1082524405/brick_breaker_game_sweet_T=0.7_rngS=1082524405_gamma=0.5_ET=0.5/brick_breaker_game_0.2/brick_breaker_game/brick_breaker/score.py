"""
Score and win/loss rules for the Brick Breaker game.

This module provides the Score class which handles scoring logic,
win conditions, and loss conditions for the game.
"""

from typing import List
from .brick import Brick


class Score:
    """
    Represents the scoring system in the Brick Breaker game.
    
    This class tracks the player's score and determines game win/lose conditions.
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
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        if destroyed_count > self._bricks_destroyed:
            # Award points for each newly destroyed brick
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
        
    def is_win(self, bricks: List[Brick]) -> bool:
        """
        Check if the player has won the game.
        
        A player wins when all bricks have been destroyed.
        
        Args:
            bricks (List[Brick]): List of all bricks in the game
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return all(brick.destroyed for brick in bricks)
        
    def is_loss(self, bricks: List[Brick], ball_y: float, screen_height: float) -> bool:
        """
        Check if the player has lost the game.
        
        A player loses when the ball falls below the screen.
        
        Args:
            bricks (List[Brick]): List of all bricks in the game
            ball_y (float): Current y-coordinate of the ball
            screen_height (float): Height of the game screen
            
        Returns:
            bool: True if the ball has fallen below the screen, False otherwise
        """
        return ball_y > screen_height