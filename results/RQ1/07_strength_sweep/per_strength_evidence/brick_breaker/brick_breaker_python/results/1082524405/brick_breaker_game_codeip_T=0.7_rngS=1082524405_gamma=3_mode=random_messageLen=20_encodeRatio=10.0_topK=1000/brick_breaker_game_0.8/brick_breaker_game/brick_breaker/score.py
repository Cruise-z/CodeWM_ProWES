"""
Score tracking and game end conditions for the Brick Breaker game.

This module handles the scoring system and determines when the game is won or lost.
"""

from typing import List
from .brick import Brick


class Score:
    """
    Tracks the player's score and game state in the Brick Breaker game.
    
    The score increases when bricks are destroyed, and the game ends when
    all bricks are cleared or the ball is missed.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize the score tracker.
        
        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0

    def update(self, bricks: List[Brick]) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks: List of all bricks in the game
        """
        # Count destroyed bricks and update score
        destroyed_count = sum(1 for brick in bricks if brick.is_destroyed())
        if destroyed_count > self._bricks_destroyed:
            # Award points for each new destroyed brick
            points_earned = (destroyed_count - self._bricks_destroyed) * 10
            self._score += points_earned
            self._bricks_destroyed = destroyed_count

    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            The current score value
        """
        return self._score

    def is_game_won(self, total_bricks: int) -> bool:
        """
        Check if the game has been won.
        
        A game is won when all bricks have been destroyed.
        
        Args:
            total_bricks: Total number of bricks in the game
            
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= total_bricks

    def is_game_lost(self, ball_missed: bool) -> bool:
        """
        Check if the game has been lost.
        
        A game is lost when the ball is missed by the paddle.
        
        Args:
            ball_missed: Boolean indicating if the ball was missed
            
        Returns:
            True if the ball was missed, False otherwise
        """
        return ball_missed

    def reset(self) -> None:
        """
        Reset the score and brick count to initial values.
        """
        self._score = 0
        self._bricks_destroyed = 0