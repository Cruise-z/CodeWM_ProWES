"""Score tracking and win/loss conditions for the brick breaker game."""

from typing import Optional


class Score:
    """Tracks the player's score and determines game outcome."""

    def __init__(self, initial_value: int = 0):
        """Initialize the score tracker.
        
        Args:
            initial_value: Starting score value (default: 0)
        """
        self._value = initial_value

    @property
    def value(self) -> int:
        """Get the current score.
        
        Returns:
            int: Current score value
        """
        return self._value

    def update(self, points: int) -> None:
        """Add points to the current score.
        
        Args:
            points: Number of points to add (can be negative)
        """
        self._value += points

    def reset(self) -> None:
        """Reset the score to zero."""
        self._value = 0

    def is_winner(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """Check if the player has won the game.
        
        Args:
            bricks_destroyed: Number of bricks destroyed so far
            total_bricks: Total number of bricks in the game
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return bricks_destroyed >= total_bricks

    def is_game_over(self, lives: int) -> bool:
        """Check if the game is over due to losing all lives.
        
        Args:
            lives: Number of remaining lives
            
        Returns:
            bool: True if no lives remain, False otherwise
        """
        return lives <= 0