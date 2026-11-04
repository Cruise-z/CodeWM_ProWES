"""
Score tracking and game end conditions for the Brick Breaker game.

This module handles the scoring system and determines win/loss conditions
based on the number of bricks destroyed and lives remaining.
"""

from typing import Optional


class Score:
    """
    Tracks the player's score and game state in the Brick Breaker game.
    
    This class manages the score calculation, win/loss conditions,
    and game over states based on brick destruction and lives.
    """

    def __init__(self, initial_score: int = 0, lives: int = 3):
        """
        Initialize the score tracker.
        
        Args:
            initial_score: Starting score (default: 0)
            lives: Number of lives the player starts with (default: 3)
        """
        self._score = initial_score
        self._lives = lives
        self._bricks_destroyed = 0
        self._total_bricks = 0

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
    def total_bricks(self) -> int:
        """
        Get the total number of bricks in the game.
        
        Returns:
            int: Total number of bricks
        """
        return self._total_bricks

    def update(self, bricks_destroyed: int = 0, lives_lost: bool = False) -> None:
        """
        Update the score based on game events.
        
        Args:
            bricks_destroyed: Number of bricks destroyed in the last event (default: 0)
            lives_lost: Whether a life was lost (default: False)
        """
        # Update bricks destroyed count
        self._bricks_destroyed += bricks_destroyed
        
        # Update score based on bricks destroyed (10 points per brick)
        self._score += bricks_destroyed * 10
        
        # Decrease lives if needed
        if lives_lost:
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
            bool: True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= self._total_bricks

    def is_game_over(self) -> bool:
        """
        Check if the game is over (no lives remaining).
        
        Returns:
            bool: True if no lives remain, False otherwise
        """
        return self._lives <= 0

    def reset(self) -> None:
        """
        Reset the score and game state to initial values.
        """
        self._score = 0
        self._lives = 3
        self._bricks_destroyed = 0
        self._total_bricks = 0