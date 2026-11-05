"""
Score tracking and game end conditions for the Brick Breaker game.

This module defines the Score class which handles scoring logic,
win/loss conditions, and game state management.
"""

from typing import Optional


class Score:
    """
    Tracks the player's score and game state in the Brick Breaker game.
    
    The score increases when bricks are destroyed and decreases when
    the ball is lost. The game ends when all bricks are destroyed
    (win condition) or when the player runs out of lives (loss condition).
    """

    def __init__(self, initial_value: int = 0) -> None:
        """
        Initialize the score tracker.
        
        Args:
            initial_value: Starting score value (default: 0)
        """
        self._value = initial_value
        self._lives = 3
        self._max_lives = 3

    @property
    def value(self) -> int:
        """
        Get the current score.
        
        Returns:
            The current score value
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

    def update(self, points: int) -> None:
        """
        Update the score by adding points.
        
        Args:
            points: Points to add to the score (can be negative)
        """
        self._value += points

    def lose_life(self) -> None:
        """
        Decrease the player's lives by one.
        
        When lives reach zero, the game is over.
        """
        self._lives -= 1

    def reset_lives(self) -> None:
        """
        Reset the player's lives to the maximum value.
        """
        self._lives = self._max_lives

    def is_game_over(self) -> bool:
        """
        Check if the game is over (no lives remaining).
        
        Returns:
            True if game is over, False otherwise
        """
        return self._lives <= 0

    def is_win(self, total_bricks: int, destroyed_bricks: int) -> bool:
        """
        Check if the player has won (all bricks destroyed).
        
        Args:
            total_bricks: Total number of bricks in the game
            destroyed_bricks: Number of bricks already destroyed
            
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return destroyed_bricks >= total_bricks

    def get_display_string(self) -> str:
        """
        Get a formatted string for displaying the score and lives.
        
        Returns:
            Formatted string showing score and lives
        """
        return f"Score: {self._value} | Lives: {self._lives}"