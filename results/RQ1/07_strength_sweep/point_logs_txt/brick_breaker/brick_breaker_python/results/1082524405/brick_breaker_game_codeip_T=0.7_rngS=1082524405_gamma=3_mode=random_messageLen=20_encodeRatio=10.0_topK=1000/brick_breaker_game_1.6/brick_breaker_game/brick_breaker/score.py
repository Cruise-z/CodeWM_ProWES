"""
Score tracking and win/loss conditions for the Brick Breaker game.

This module manages the player's score and determines game end conditions
based on brick destruction and ball loss.
"""

from typing import List
from .brick import Brick


class Score:
    """
    Tracks the player's score and game state in the Brick Breaker game.
    
    The score increases when bricks are destroyed and decreases when the ball
    is lost. Game ends when all bricks are destroyed or the ball is lost.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize the score tracker with an optional starting score.
        
        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._lives = 3

    @property
    def value(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score value
        """
        return self._score

    @property
    def lives(self) -> int:
        """
        Get the remaining lives.
        
        Returns:
            int: The number of remaining lives
        """
        return self._lives

    def update(self, bricks: List[Brick]) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks: List of all bricks in the game
        """
        # Count destroyed bricks and update score
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        self._score = destroyed_count * 10

    def lose_life(self) -> None:
        """
        Decrease the player's lives by one.
        
        This is called when the ball is lost.
        """
        self._lives -= 1

    def is_game_over(self, bricks: List[Brick]) -> bool:
        """
        Check if the game is over (all bricks destroyed or no lives left).
        
        Args:
            bricks: List of all bricks in the game
            
        Returns:
            bool: True if game is over, False otherwise
        """
        # Game is over if all bricks are destroyed or player has no lives
        return len(bricks) == 0 or self._lives <= 0

    def is_win(self, bricks: List[Brick]) -> bool:
        """
        Check if the player has won (all bricks destroyed).
        
        Args:
            bricks: List of all bricks in the game
            
        Returns:
            bool: True if player has won, False otherwise
        """
        # Player wins if all bricks are destroyed
        return len(bricks) > 0 and all(brick.destroyed for brick in bricks)