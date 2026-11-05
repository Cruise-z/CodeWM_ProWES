"""
Score tracking and game end conditions for the Brick Breaker game.

This module handles the scoring system and determines win/lose conditions
based on the number of bricks destroyed and lives remaining.
"""

from typing import Optional


class Score:
    """
    Tracks the player's score and game state in the Brick Breaker game.
    
    This class manages the score, lives, and game over/win conditions.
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

    def update(self, bricks_destroyed: int, bricks_total: int) -> None:
        """
        Update score and game state based on bricks destroyed.
        
        Args:
            bricks_destroyed: Number of bricks destroyed since last update
            bricks_total: Total number of bricks in the game
        """
        self._bricks_destroyed += bricks_destroyed
        self._total_bricks = bricks_total
        
        # Update score (10 points per brick)
        self._score += bricks_destroyed * 10

    def lose_life(self) -> None:
        """
        Decrease the player's lives by one.
        
        This is called when the ball falls below the paddle.
        """
        self._lives -= 1

    def is_game_over(self) -> bool:
        """
        Check if the game is over (no lives remaining).
        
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
        return self._bricks_destroyed >= self._total_bricks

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