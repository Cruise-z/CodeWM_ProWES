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
    is lost. The game ends when all bricks are destroyed or the player loses
    all lives.
    """

    def __init__(self, initial_score: int = 0, lives: int = 3) -> None:
        """
        Initialize the score tracker with starting values.
        
        Args:
            initial_score: Starting score (default: 0)
            lives: Starting number of lives (default: 3)
        """
        self._score = initial_score
        self._lives = lives
        self._bricks_destroyed = 0

    @property
    def score(self) -> int:
        """Get the current score."""
        return self._score

    @property
    def lives(self) -> int:
        """Get the remaining lives."""
        return self._lives

    @property
    def bricks_destroyed(self) -> int:
        """Get the number of bricks destroyed."""
        return self._bricks_destroyed

    def update(self, bricks: List[Brick]) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks: List of all bricks in the game
        """
        # Count destroyed bricks
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        
        # Update score if new bricks were destroyed
        if destroyed_count > self._bricks_destroyed:
            # Award points for each destroyed brick
            points_earned = (destroyed_count - self._bricks_destroyed) * 10
            self._score += points_earned
            self._bricks_destroyed = destroyed_count

    def lose_life(self) -> None:
        """
        Decrease the player's lives by one.
        
        This is called when the ball is lost.
        """
        self._lives -= 1

    def is_game_over(self, bricks: List[Brick]) -> bool:
        """
        Check if the game is over (no lives left or all bricks destroyed).
        
        Args:
            bricks: List of all bricks in the game
            
        Returns:
            True if the game should end, False otherwise
        """
        # Game over if no lives remain
        if self._lives <= 0:
            return True
        
        # Game over if all bricks are destroyed
        return all(brick.destroyed for brick in bricks)

    def is_win(self, bricks: List[Brick]) -> bool:
        """
        Check if the player has won (all bricks destroyed).
        
        Args:
            bricks: List of all bricks in the game
            
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return all(brick.destroyed for brick in bricks)