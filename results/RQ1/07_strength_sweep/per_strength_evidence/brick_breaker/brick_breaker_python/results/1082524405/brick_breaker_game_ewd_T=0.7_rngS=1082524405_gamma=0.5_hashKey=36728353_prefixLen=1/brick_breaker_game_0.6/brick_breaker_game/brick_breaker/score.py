"""
Score management for the Brick Breaker game.

This module defines the Score class which handles the player's score,
tracking of destroyed bricks, and determination of win/loss conditions.
"""

from typing import List
from .brick import Brick


class Score:
    """
    Represents the score tracking system in the Brick Breaker game.
    
    This class manages the player's score, tracks destroyed bricks,
    and determines when the player has won or lost the game.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize the score tracker with an optional initial score.
        
        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0

    @property
    def score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score
        """
        return self._score

    @property
    def bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.
        
        Returns:
            int: Number of bricks destroyed
        """
        return self._bricks_destroyed

    def update(self, bricks: List[Brick]) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks: List of all bricks in the game
        """
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        if destroyed_count > self._bricks_destroyed:
            # Calculate points based on how many new bricks were destroyed
            new_destroyed = destroyed_count - self._bricks_destroyed
            self._score += new_destroyed * 10
            self._bricks_destroyed = destroyed_count

    def is_win(self, total_bricks: int) -> bool:
        """
        Check if the player has won the game.
        
        Args:
            total_bricks: Total number of bricks in the game
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= total_bricks

    def is_loss(self, bricks: List[Brick], ball_y: float, screen_height: float) -> bool:
        """
        Check if the player has lost the game.
        
        Args:
            bricks: List of all bricks in the game
            ball_y: Current y-coordinate of the ball
            screen_height: Height of the game screen
            
        Returns:
            bool: True if the ball has fallen below the screen, False otherwise
        """
        # Player loses if ball falls below the screen
        if ball_y > screen_height:
            return True
        return False