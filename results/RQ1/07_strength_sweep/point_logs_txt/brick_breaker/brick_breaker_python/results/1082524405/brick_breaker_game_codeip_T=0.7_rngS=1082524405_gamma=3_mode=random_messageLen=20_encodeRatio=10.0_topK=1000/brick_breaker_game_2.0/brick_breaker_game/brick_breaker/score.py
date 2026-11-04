"""
Score tracking and game end conditions for the Brick Breaker game.

This module defines the Score class which handles scoring logic,
win/loss conditions, and game state management.
"""

from typing import List


class Score:
    """
    Tracks the player's score and determines game end conditions.
    
    The score increases when bricks are destroyed and decreases
    when the ball is lost. The game ends when all bricks are destroyed
    or when the player runs out of lives.
    """

    def __init__(self, initial_score: int = 0, lives: int = 3):
        """
        Initialize the Score tracker with starting values.
        
        Args:
            initial_score (int): Starting score value (default: 0)
            lives (int): Number of lives the player starts with (default: 3)
        """
        self._score = initial_score
        self._lives = lives
        self._bricks_destroyed = 0
        self._max_bricks = 0
        
    def add_points(self, points: int) -> None:
        """
        Add points to the current score.
        
        Args:
            points (int): Points to add to the score
        """
        self._score += points
        
    def lose_life(self) -> None:
        """
        Decrease the number of lives by one.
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
        Get the remaining lives.
        
        Returns:
            int: The number of remaining lives
        """
        return self._lives
        
    def increment_bricks_destroyed(self) -> None:
        """
        Increment the count of destroyed bricks.
        """
        self._bricks_destroyed += 1
        
    def set_total_bricks(self, total: int) -> None:
        """
        Set the total number of bricks in the level.
        
        Args:
            total (int): Total number of bricks in the level
        """
        self._max_bricks = total
        
    def is_game_won(self) -> bool:
        """
        Check if the game has been won.
        
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= self._max_bricks
        
    def is_game_over(self) -> bool:
        """
        Check if the game is over (no lives left).
        
        Returns:
            bool: True if no lives remain, False otherwise
        """
        return self._lives <= 0
        
    def reset(self, initial_score: int = 0, lives: int = 3) -> None:
        """
        Reset the score and lives to initial values.
        
        Args:
            initial_score (int): Starting score value (default: 0)
            lives (int): Number of lives to reset to (default: 3)
        """
        self._score = initial_score
        self._lives = lives
        self._bricks_destroyed = 0
        self._max_bricks = 0