"""Score tracking and win/loss rules for the brick breaker game."""

from typing import Union


class Score:
    """Tracks the player's score in the brick breaker game."""

    def __init__(self, initial_value: int = 0):
        """Initialize the score tracker.
        
        Args:
            initial_value: The starting score value.
        """
        self._value = initial_value

    @property
    def value(self) -> int:
        """Get the current score value.
        
        Returns:
            The current score.
        """
        return self._value

    def update(self, points: Union[int, float]) -> None:
        """Update the score by adding points.
        
        Args:
            points: Points to add to the current score.
        """
        self._value += int(points)

    def reset(self) -> None:
        """Reset the score to zero."""
        self._value = 0

    def is_win(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """Check if the player has won the game.
        
        Args:
            bricks_destroyed: Number of bricks destroyed.
            total_bricks: Total number of bricks in the level.
            
        Returns:
            True if all bricks have been destroyed, False otherwise.
        """
        return bricks_destroyed >= total_bricks

    def is_loss(self, lives: int) -> bool:
        """Check if the player has lost the game.
        
        Args:
            lives: Number of remaining lives.
            
        Returns:
            True if no lives remain, False otherwise.
        """
        return lives <= 0