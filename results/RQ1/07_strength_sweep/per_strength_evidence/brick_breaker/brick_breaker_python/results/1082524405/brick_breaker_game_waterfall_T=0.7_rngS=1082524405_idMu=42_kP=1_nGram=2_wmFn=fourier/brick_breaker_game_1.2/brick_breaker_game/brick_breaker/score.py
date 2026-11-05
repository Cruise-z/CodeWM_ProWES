"""
Score tracking and win/loss conditions for the Brick Breaker game.

This module provides the Score class which manages the player's score
and determines game over conditions based on lives and bricks remaining.
"""

from typing import Optional


class Score:
    """
    Tracks the player's score and game state in the Brick Breaker game.
    
    This class manages the current score, lives, and determines when the
    game should end based on win or loss conditions.
    """

    def __init__(self, initial_score: int = 0, initial_lives: int = 3):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score (int): Starting score, defaults to 0
            initial_lives (int): Starting number of lives, defaults to 3
        """
        self._score = initial_score
        self._lives = initial_lives
        self._bricks_destroyed = 0
        self._total_bricks = 0
        
    def update(self, points: int, bricks_destroyed: int = 0) -> None:
        """
        Update the score and track bricks destroyed.
        
        Args:
            points (int): Points to add to the current score
            bricks_destroyed (int): Number of bricks destroyed in this update, defaults to 0
        """
        self._score += points
        self._bricks_destroyed += bricks_destroyed
        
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
        
    def lose_life(self) -> None:
        """
        Decrease the number of lives by one.
        
        This method should be called when the ball falls below the paddle.
        """
        self._lives -= 1
        
    def set_total_bricks(self, total_bricks: int) -> None:
        """
        Set the total number of bricks in the level.
        
        Args:
            total_bricks (int): Total number of bricks in the current level
        """
        self._total_bricks = total_bricks
        
    def get_bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed so far.
        
        Returns:
            int: Number of bricks destroyed
        """
        return self._bricks_destroyed
        
    def is_game_over(self) -> bool:
        """
        Check if the game is over due to losing all lives.
        
        Returns:
            bool: True if game is over (no lives remaining), False otherwise
        """
        return self._lives <= 0
        
    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        The player wins when all bricks have been destroyed.
        
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return self._total_bricks > 0 and self._bricks_destroyed >= self._total_bricks
        
    def reset(self, initial_score: int = 0, initial_lives: int = 3) -> None:
        """
        Reset the score and game state.
        
        Args:
            initial_score (int): Starting score, defaults to 0
            initial_lives (int): Starting number of lives, defaults to 3
        """
        self._score = initial_score
        self._lives = initial_lives
        self._bricks_destroyed = 0
        self._total_bricks = 0