"""Score tracking and win/loss rules for the brick breaker game."""

from typing import Union


class Score:
    """Tracks the player's score in the brick breaker game."""

    def __init__(self, initial_value: int = 0):
        """Initialize the score.
        
        Args:
            initial_value: The initial score value.
        """
        self._value = initial_value

    @property
    def value(self) -> int:
        """Get the current score value.
        
        Returns:
            The current score value.
        """
        return self._value

    def update(self, points: int) -> None:
        """Update the score by adding points.
        
        Args:
            points: Points to add to the current score.
        """
        self._value += points

    def is_winner(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """Check if the player has won the game.
        
        Args:
            bricks_destroyed: Number of bricks that have been destroyed.
            total_bricks: Total number of bricks in the game.
            
        Returns:
            True if all bricks have been destroyed, False otherwise.
        """
        return bricks_destroyed >= total_bricks

    def is_loser(self, balls_left: int) -> bool:
        """Check if the player has lost the game.
        
        Args:
            balls_left: Number of balls remaining.
            
        Returns:
            True if no balls are left, False otherwise.
        """
        return balls_left <= 0