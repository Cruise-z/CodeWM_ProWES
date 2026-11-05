"""
Score module for the Brick Breaker game.

This module defines the Score class which handles the game's scoring system,
including updating points and determining win/loss conditions.
"""

from typing import Optional


class Score:
    """
    Represents the score in the Brick Breaker game.
    
    The score tracks the player's points and determines if the game has been won
    or lost based on the number of bricks destroyed and lives remaining.
    """

    def __init__(self, initial_score: int = 0, max_lives: int = 3) -> None:
        """
        Initialize the Score with initial values.
        
        Args:
            initial_score (int): Starting score (default: 0)
            max_lives (int): Maximum number of lives the player has (default: 3)
        """
        self._score = initial_score
        self._max_lives = max_lives
        self._lives = max_lives
        self._bricks_destroyed = 0
        self._total_bricks = 0

    def update(self, points: int = 10) -> None:
        """
        Update the score by adding points.
        
        Args:
            points (int): Points to add to the current score (default: 10)
        """
        self._score += points

    def lose_life(self) -> None:
        """
        Decrease the player's remaining lives by one.
        """
        self._lives -= 1

    def destroy_brick(self) -> None:
        """
        Increment the count of destroyed bricks.
        """
        self._bricks_destroyed += 1

    def set_total_bricks(self, total: int) -> None:
        """
        Set the total number of bricks in the game.
        
        Args:
            total (int): Total number of bricks in the level
        """
        self._total_bricks = total

    @property
    def value(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score
        """
        return self._score

    @property
    def lives(self) -> int:
        """
        Get the remaining lives.
        
        Returns:
            int: Number of remaining lives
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
        Get the total number of bricks.
        
        Returns:
            int: Total number of bricks in the level
        """
        return self._total_bricks

    def is_game_over(self) -> bool:
        """
        Check if the game is over due to losing all lives.
        
        Returns:
            bool: True if game is over (no lives left), False otherwise
        """
        return self._lives <= 0

    def is_win(self) -> bool:
        """
        Check if the player has won by destroying all bricks.
        
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= self._total_bricks

    def reset(self) -> None:
        """
        Reset the score, lives, and brick counters to initial values.
        """
        self._score = 0
        self._lives = self._max_lives
        self._bricks_destroyed = 0
        self._total_bricks = 0