"""
Score tracking and game end conditions for the brick breaker game.

This module manages the player's score and determines game win/loss states.
"""

from typing import Optional


class Score:
    """
    Tracks the player's score and game state in the brick breaker game.
    
    The score increases when bricks are destroyed and decreases when the ball 
    falls below the paddle. Game ends when all bricks are cleared or lives are exhausted.
    """
    
    def __init__(self, initial_score: int = 0, lives: int = 3):
        """
        Initialize the score tracker with starting values.
        
        Args:
            initial_score (int): Starting score (default: 0)
            lives (int): Number of lives the player starts with (default: 3)
        """
        self._score = initial_score
        self._lives = lives
        self._bricks_destroyed = 0
        self._max_bricks = 0
        
    def add_points(self, points: int) -> None:
        """
        Add points to the player's score.
        
        Args:
            points (int): Points to add to the score
        """
        self._score += points
        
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
        Check if the game is over (no lives remaining).
        
        Returns:
            bool: True if no lives remain, False otherwise
        """
        return self._lives <= 0
        
    def reset(self, initial_score: int = 0, lives: int = 3) -> None:
        """
        Reset the score and game state.
        
        Args:
            initial_score (int): Starting score (default: 0)
            lives (int): Number of lives to start with (default: 3)
        """
        self.__init__(initial_score, lives)