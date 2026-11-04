"""
Score tracking and game end conditions for the Brick Breaker game.

This module handles the scoring system and determines win/lose conditions
based on the number of bricks destroyed and lives remaining.
"""

from typing import Optional


class Score:
    """
    Tracks the player's score and game state in the Brick Breaker game.
    
    This class manages the score, lives, and game over conditions.
    """

    def __init__(self, initial_score: int = 0, initial_lives: int = 3) -> None:
        """
        Initialize the score tracker.
        
        Args:
            initial_score: Starting score (default: 0)
            initial_lives: Starting number of lives (default: 3)
        """
        self._score = initial_score
        self._lives = initial_lives
        self._bricks_destroyed = 0
        self._max_bricks = 0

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

    @property
    def max_bricks(self) -> int:
        """Get the total number of bricks in the game."""
        return self._max_bricks

    def set_total_bricks(self, count: int) -> None:
        """
        Set the total number of bricks in the game.
        
        Args:
            count: Total number of bricks
        """
        self._max_bricks = count

    def update(self, bricks_destroyed: int) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks_destroyed: Number of bricks destroyed in the current frame
        """
        self._bricks_destroyed += bricks_destroyed
        # Each brick gives 10 points
        self._score += bricks_destroyed * 10

    def lose_life(self) -> None:
        """Decrease the player's lives by one."""
        self._lives -= 1

    def is_game_over(self) -> bool:
        """
        Check if the game is over (no lives left).
        
        Returns:
            True if game is over, False otherwise
        """
        return self._lives <= 0

    def is_win(self) -> bool:
        """
        Check if the player has won (all bricks destroyed).
        
        Returns:
            True if player has won, False otherwise
        """
        return self._bricks_destroyed >= self._max_bricks and self._max_bricks > 0

    def reset(self, initial_score: int = 0, initial_lives: int = 3) -> None:
        """
        Reset the score and lives to initial values.
        
        Args:
            initial_score: Starting score (default: 0)
            initial_lives: Starting number of lives (default: 3)
        """
        self._score = initial_score
        self._lives = initial_lives
        self._bricks_destroyed = 0
        self._max_bricks = 0