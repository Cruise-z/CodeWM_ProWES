"""
Score tracking and win/loss conditions for the brick breaker game.

This module manages the game score and determines win/loss conditions
based on the number of bricks destroyed and lives remaining.
"""

from typing import List
from .brick import Brick


class Score:
    """
    Manages the score and game state conditions for the brick breaker game.
    
    Tracks the player's score based on bricks destroyed and handles win/loss conditions.
    """

    def __init__(self, initial_score: int = 0, lives: int = 3):
        """
        Initialize the score manager.
        
        Args:
            initial_score: Starting score (default: 0)
            lives: Number of lives the player starts with (default: 3)
        """
        self._score = initial_score
        self._lives = lives
        self._bricks_destroyed = 0

    @property
    def score(self) -> int:
        """
        Get the current score.
        
        Returns:
            The current score
        """
        return self._score

    @property
    def lives(self) -> int:
        """
        Get the remaining lives.
        
        Returns:
            The number of remaining lives
        """
        return self._lives

    @property
    def bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.
        
        Returns:
            The number of bricks destroyed
        """
        return self._bricks_destroyed

    def update(self, bricks: List[Brick]) -> None:
        """
        Update the score based on destroyed bricks and check game conditions.
        
        Args:
            bricks: List of all bricks in the game
        """
        # Count destroyed bricks and update score
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        new_destroyed = destroyed_count - self._bricks_destroyed
        
        # Update score based on destroyed bricks (10 points per brick)
        self._score += new_destroyed * 10
        self._bricks_destroyed = destroyed_count

    def lose_life(self) -> None:
        """
        Decrease the player's lives by one.
        """
        self._lives -= 1

    def is_game_over(self) -> bool:
        """
        Check if the game is over due to loss of all lives.
        
        Returns:
            True if game is over (no lives left), False otherwise
        """
        return self._lives <= 0

    def is_win(self, bricks: List[Brick]) -> bool:
        """
        Check if the player has won by destroying all bricks.
        
        Args:
            bricks: List of all bricks in the game
            
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return all(brick.destroyed for brick in bricks)

    def reset(self, initial_score: int = 0, lives: int = 3) -> None:
        """
        Reset the score and lives to initial values.
        
        Args:
            initial_score: Starting score (default: 0)
            lives: Number of lives to reset to (default: 3)
        """
        self._score = initial_score
        self._lives = lives
        self._bricks_destroyed = 0