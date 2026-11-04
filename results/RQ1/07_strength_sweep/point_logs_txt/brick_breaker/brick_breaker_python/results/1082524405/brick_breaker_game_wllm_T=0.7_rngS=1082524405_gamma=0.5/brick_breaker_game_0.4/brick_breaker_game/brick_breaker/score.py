"""
Score tracking and game end conditions for the Brick Breaker game.

This module manages the player's score and determines win/loss conditions
based on the number of bricks destroyed.
"""

from typing import List
from .brick import Brick


class Score:
    """
    Manages the player's score and game end conditions.
    
    Tracks the current score and determines when the player wins
    by destroying all bricks or loses by running out of lives.
    """

    def __init__(self, initial_score: int = 0, lives: int = 3):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score (int): Starting score, defaults to 0
            lives (int): Number of lives the player starts with, defaults to 3
        """
        self._score = initial_score
        self._lives = lives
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
            # Award points for each newly destroyed brick
            points_earned = (destroyed_count - self._bricks_destroyed) * 10
            self._score += points_earned
            self._bricks_destroyed = destroyed_count
            
    def lose_life(self) -> None:
        """
        Decrease the player's remaining lives by one.
        """
        self._lives -= 1
        
    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score
        """
        return self._score
        
    def get_lives(self) -> int:
        """
        Get the number of remaining lives.
        
        Returns:
            int: The number of remaining lives
        """
        return self._lives
        
    def has_won(self, bricks: List[Brick]) -> bool:
        """
        Check if the player has won the game.
        
        A player wins by destroying all bricks.
        
        Args:
            bricks (List[Brick]): List of all bricks in the game
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return all(brick.destroyed for brick in bricks)
        
    def has_lost(self) -> bool:
        """
        Check if the player has lost the game.
        
        A player loses when they run out of lives.
        
        Returns:
            bool: True if no lives remain, False otherwise
        """
        return self._lives <= 0