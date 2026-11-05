"""
Score tracking and game end conditions for the Brick Breaker game.

This module handles the scoring system and determines win/lose conditions
based on the number of bricks destroyed and lives remaining.
"""

from typing import Optional


class Score:
    """
    Tracks the player's score and game state in the Brick Breaker game.
    
    This class manages the score, lives, and game end conditions such as
    winning when all bricks are destroyed or losing when lives run out.
    """

    def __init__(self, initial_score: int = 0, initial_lives: int = 3) -> None:
        """
        Initialize the score tracker with starting values.
        
        Args:
            initial_score: Starting score (default: 0)
            initial_lives: Starting number of lives (default: 3)
        """
        self._score = initial_score
        self._lives = initial_lives
        self._bricks_destroyed = 0
        self._total_bricks = 0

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
    def total_bricks(self) -> int:
        """Get the total number of bricks in the game."""
        return self._total_bricks

    def update(self, bricks_destroyed: int, brick_points: int = 10) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks_destroyed: Number of bricks destroyed in the current frame
            brick_points: Points awarded per brick (default: 10)
        """
        self._bricks_destroyed += bricks_destroyed
        self._score += bricks_destroyed * brick_points

    def lose_life(self) -> None:
        """Decrease the player's lives by one."""
        self._lives -= 1

    def set_total_bricks(self, count: int) -> None:
        """
        Set the total number of bricks in the game.
        
        Args:
            count: Total number of bricks
        """
        self._total_bricks = count

    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= self._total_bricks

    def is_lose(self) -> bool:
        """
        Check if the player has lost the game.
        
        Returns:
            True if no lives remain, False otherwise
        """
        return self._lives <= 0

    def reset(self, initial_score: int = 0, initial_lives: int = 3) -> None:
        """
        Reset the score and game state.
        
        Args:
            initial_score: Starting score (default: 0)
            initial_lives: Starting number of lives (default: 3)
        """
        self._score = initial_score
        self._lives = initial_lives
        self._bricks_destroyed = 0
        self._total_bricks = 0