"""
Score tracking and win/loss conditions for the brick breaker game.

This module handles the scoring system and determines when the game is won or lost.
"""

from typing import Optional


class Score:
    """
    Tracks the player's score and game state in the brick breaker game.
    
    The score increases when bricks are destroyed and decreases when the ball
    is missed. The game ends when all bricks are destroyed (win) or when the
    ball is missed too many times (lose).
    """
    
    def __init__(self, initial_score: int = 0, lives: int = 3):
        """
        Initialize the score tracker with starting values.
        
        Args:
            initial_score: Starting score (default: 0)
            lives: Number of lives the player starts with (default: 3)
        """
        self._score = initial_score
        self._lives = lives
        self._bricks_destroyed = 0
        self._max_bricks = 0
    
    @property
    def score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: Current score
        """
        return self._score
    
    @property
    def lives(self) -> int:
        """
        Get the remaining lives.
        
        Returns:
            int: Remaining lives
        """
        return self._lives
    
    @property
    def bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.
        
        Returns:
            int: Number of bricks destroyed
        """
        return self._bricks_destroyed
    
    @property
    def max_bricks(self) -> int:
        """
        Get the total number of bricks in the game.
        
        Returns:
            int: Total number of bricks
        """
        return self._max_bricks
    
    def set_max_bricks(self, count: int) -> None:
        """
        Set the total number of bricks in the game.
        
        Args:
            count: Total number of bricks
        """
        self._max_bricks = count
    
    def update(self, brick_destroyed: bool = False, ball_missed: bool = False) -> None:
        """
        Update the score based on game events.
        
        Args:
            brick_destroyed: Whether a brick was destroyed (default: False)
            ball_missed: Whether the ball was missed (default: False)
        """
        if brick_destroyed:
            self._score += 10
            self._bricks_destroyed += 1
        elif ball_missed:
            self._lives -= 1
            self._score = max(0, self._score - 5)
    
    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= self._max_bricks and self._max_bricks > 0
    
    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.
        
        Returns:
            bool: True if no lives remain, False otherwise
        """
        return self._lives <= 0
    
    def reset(self) -> None:
        """
        Reset the score and lives to initial values.
        """
        self._score = 0
        self._lives = 3
        self._bricks_destroyed = 0
        self._max_bricks = 0