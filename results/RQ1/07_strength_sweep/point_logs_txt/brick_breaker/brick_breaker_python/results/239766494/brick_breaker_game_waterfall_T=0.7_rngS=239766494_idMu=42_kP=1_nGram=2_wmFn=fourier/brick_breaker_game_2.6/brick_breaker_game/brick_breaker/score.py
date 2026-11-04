"""Score tracking and win/loss rules for the brick breaker game."""

from typing import Optional


class Score:
    """Tracks the player's score in the brick breaker game."""

    def __init__(self, initial_value: int = 0):
        """Initialize the score with an optional initial value.
        
        Args:
            initial_value: The starting score value (default: 0).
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

    def is_win(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """Check if the player has won the game.
        
        Args:
            bricks_destroyed: Number of bricks that have been destroyed.
            total_bricks: Total number of bricks in the game.
            
        Returns:
            True if all bricks have been destroyed, False otherwise.
        """
        return bricks_destroyed >= total_bricks

    def is_loss(self, bricks_remaining: int, max_lives: int, current_lives: int) -> bool:
        """Check if the player has lost the game.
        
        Args:
            bricks_remaining: Number of bricks remaining to be destroyed.
            max_lives: Maximum number of lives the player has.
            current_lives: Current number of lives the player has.
            
        Returns:
            True if the player has no lives remaining, False otherwise.
        """
        return current_lives <= 0