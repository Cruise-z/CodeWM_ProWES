"""
Score tracking and game end conditions for the Brick Breaker game.

This module defines the Score class which manages the player's score
and determines win/loss conditions based on bricks destroyed and lives remaining.
"""

from typing import Optional


class Score:
    """
    Represents the score tracking system for the Brick Breaker game.
    
    This class manages the player's score, tracks lives, and determines
    game over conditions based on brick destruction and remaining lives.
    """

    def __init__(self, initial_lives: int = 3):
        """
        Initialize a new Score instance.
        
        Args:
            initial_lives (int): Number of lives the player starts with. Defaults to 3.
        """
        self._points = 0
        self._lives = initial_lives
        self._bricks_destroyed = 0
        self._total_bricks = 0

    @property
    def points(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score.
        """
        return self._points

    @property
    def lives(self) -> int:
        """
        Get the remaining lives.
        
        Returns:
            int: The number of remaining lives.
        """
        return self._lives

    @property
    def bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.
        
        Returns:
            int: The number of bricks destroyed.
        """
        return self._bricks_destroyed

    @property
    def total_bricks(self) -> int:
        """
        Get the total number of bricks in the game.
        
        Returns:
            int: The total number of bricks.
        """
        return self._total_bricks

    def update(self, bricks_destroyed: int = 0, lives_lost: int = 0) -> None:
        """
        Update the score and game state.
        
        Args:
            bricks_destroyed (int): Number of bricks destroyed in the last update. Defaults to 0.
            lives_lost (int): Number of lives lost in the last update. Defaults to 0.
        """
        self._bricks_destroyed += bricks_destroyed
        self._lives -= lives_lost
        
        # Award points for each brick destroyed (10 points per brick)
        self._points += bricks_destroyed * 10

    def is_game_over(self) -> bool:
        """
        Check if the game is over (no lives remaining).
        
        Returns:
            bool: True if game is over, False otherwise.
        """
        return self._lives <= 0

    def is_win(self) -> bool:
        """
        Check if the player has won (all bricks destroyed).
        
        Returns:
            bool: True if player has won, False otherwise.
        """
        return self._bricks_destroyed >= self._total_bricks and self._total_bricks > 0

    def set_total_bricks(self, count: int) -> None:
        """
        Set the total number of bricks in the game.
        
        Args:
            count (int): Total number of bricks.
        """
        self._total_bricks = count

    def reset(self) -> None:
        """
        Reset the score and game state to initial values.
        """
        self._points = 0
        self._lives = 3
        self._bricks_destroyed = 0
        self._total_bricks = 0