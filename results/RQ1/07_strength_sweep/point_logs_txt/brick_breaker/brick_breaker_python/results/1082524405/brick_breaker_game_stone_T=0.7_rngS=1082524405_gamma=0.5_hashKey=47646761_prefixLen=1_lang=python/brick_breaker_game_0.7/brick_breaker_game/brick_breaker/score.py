"""
Score tracking and game end conditions for the Brick Breaker game.

This module handles the scoring system and determines win/loss conditions
based on the number of bricks destroyed and lives remaining.
"""

from typing import List
from .brick import Brick


class Score:
    """
    Tracks the player's score and game state in the Brick Breaker game.
    
    This class manages the scoring system, including points for destroying
    bricks and determining win/loss conditions.
    """

    def __init__(self, initial_score: int = 0, lives: int = 3):
        """
        Initialize the score tracker with initial values.
        
        Args:
            initial_score (int): Starting score (default: 0).
            lives (int): Starting number of lives (default: 3).
        """
        self._score = initial_score
        self._lives = lives
        self._bricks_destroyed = 0

    @property
    def score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score.
        """
        return self._score

    @property
    def lives(self) -> int:
        """
        Get the remaining lives.
        
        Returns:
            int: The number of lives remaining.
        """
        return self._lives

    @property
    def bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.
        
        Returns:
            int: Number of bricks destroyed so far.
        """
        return self._bricks_destroyed

    def update(self, bricks: List[Brick]) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks (List[Brick]): List of bricks to check for destruction.
        """
        # Count destroyed bricks and update score
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        self._bricks_destroyed = destroyed_count
        
        # Update score based on destroyed bricks (10 points per brick)
        self._score = destroyed_count * 10

    def lose_life(self) -> None:
        """
        Decrease the player's lives by one.
        """
        self._lives -= 1

    def is_game_over(self) -> bool:
        """
        Check if the game is over (no lives remaining).
        
        Returns:
            bool: True if game is over, False otherwise.
        """
        return self._lives <= 0

    def is_win(self, total_bricks: int) -> bool:
        """
        Check if the player has won (all bricks destroyed).
        
        Args:
            total_bricks (int): Total number of bricks in the game.
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise.
        """
        return self._bricks_destroyed >= total_bricks