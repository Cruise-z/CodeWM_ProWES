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
    
    The score increases when bricks are destroyed and decreases when the
    ball is lost. The game ends when all bricks are destroyed or the ball
    is lost too many times.
    """

    def __init__(self, initial_score: int = 0, max_lives: int = 3) -> None:
        """
        Initialize the score tracker.
        
        Args:
            initial_score: Starting score (default: 0)
            max_lives: Maximum number of lives before game over (default: 3)
        """
        self._score = initial_score
        self._lives = max_lives
        self._max_lives = max_lives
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
        
        # Calculate points earned since last update
        new_bricks_destroyed = destroyed_count - self._bricks_destroyed
        if new_bricks_destroyed > 0:
            self._score += new_bricks_destroyed * 10
            self._bricks_destroyed = destroyed_count

    def lose_life(self) -> None:
        """
        Decrease the player's lives by one.
        
        This is called when the ball is lost.
        """
        self._lives -= 1

    def reset_lives(self) -> None:
        """
        Reset the player's lives to the maximum value.
        """
        self._lives = self._max_lives

    def is_game_over(self, bricks: List[Brick]) -> bool:
        """
        Check if the game is over (no lives left or all bricks destroyed).
        
        Args:
            bricks: List of all bricks in the game
            
        Returns:
            True if the game should end, False otherwise
        """
        # Game over if no lives left
        if self._lives <= 0:
            return True
        
        # Game over if all bricks destroyed
        return all(brick.destroyed for brick in bricks)

    def is_win(self, bricks: List[Brick]) -> bool:
        """
        Check if the player has won (all bricks destroyed).
        
        Args:
            bricks: List of all bricks in the game
            
        Returns:
            True if the player has won, False otherwise
        """
        return all(brick.destroyed for brick in bricks)