"""
Score tracking and game rules for the Brick Breaker game.

This module defines the Score class which handles scoring logic,
win/loss conditions, and game state management.
"""

from typing import Optional


class Score:
    """
    Represents the score tracking system for the Brick Breaker game.
    
    This class manages the player's score and determines game win/loss conditions
    based on the number of bricks destroyed and lives remaining.
    """

    def __init__(self, initial_value: int = 0) -> None:
        """
        Initialize a new Score instance.
        
        Args:
            initial_value: The initial score value (default: 0)
        """
        self._value = initial_value
        self._lives = 3  # Player starts with 3 lives
        self._bricks_destroyed = 0
        self._total_bricks = 0  # Total bricks in the game

    @property
    def value(self) -> int:
        """
        Get the current score value.
        
        Returns:
            The current score
        """
        return self._value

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
            The count of destroyed bricks
        """
        return self._bricks_destroyed

    @property
    def total_bricks(self) -> int:
        """
        Get the total number of bricks in the game.
        
        Returns:
            The total brick count
        """
        return self._total_bricks

    def update(self, points: int) -> None:
        """
        Update the score by adding points.
        
        Args:
            points: Points to add to the current score
        """
        self._value += points

    def lose_life(self) -> None:
        """
        Decrease the player's lives by one.
        
        This is called when the ball falls below the paddle.
        """
        self._lives -= 1

    def increment_bricks_destroyed(self) -> None:
        """
        Increment the count of destroyed bricks.
        
        This should be called whenever a brick is successfully destroyed.
        """
        self._bricks_destroyed += 1

    def set_total_bricks(self, count: int) -> None:
        """
        Set the total number of bricks in the game.
        
        Args:
            count: Total number of bricks
        """
        self._total_bricks = count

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
        return self._bricks_destroyed >= self._total_bricks

    def reset(self) -> None:
        """
        Reset the score and game state to initial values.
        """
        self._value = 0
        self._lives = 3
        self._bricks_destroyed = 0
        self._total_bricks = 0