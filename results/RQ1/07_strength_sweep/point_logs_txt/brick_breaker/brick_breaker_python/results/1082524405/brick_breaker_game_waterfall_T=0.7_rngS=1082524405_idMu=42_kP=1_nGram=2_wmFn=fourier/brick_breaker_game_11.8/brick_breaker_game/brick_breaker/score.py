"""Score tracking and win/loss rules for the brick breaker game."""

from typing import Optional


class Score:
    """Tracks the player's score in the brick breaker game."""

    def __init__(self, initial_value: int = 0):
        """Initialize the score tracker.
        
        Args:
            initial_value: The initial score value (default: 0).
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
            points: The number of points to add to the score.
        """
        self._value += points

    def reset(self) -> None:
        """Reset the score to zero."""
        self._value = 0

    def is_win(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """Check if the player has won the game.
        
        Args:
            bricks_destroyed: The number of bricks that have been destroyed.
            total_bricks: The total number of bricks in the game.
            
        Returns:
            True if all bricks have been destroyed, False otherwise.
        """
        return bricks_destroyed >= total_bricks

    def is_loss(self, bricks_destroyed: int, total_bricks: int, 
                max_lives: Optional[int] = None, lives_left: Optional[int] = None) -> bool:
        """Check if the player has lost the game.
        
        Args:
            bricks_destroyed: The number of bricks that have been destroyed.
            total_bricks: The total number of bricks in the game.
            max_lives: The maximum number of lives the player has (optional).
            lives_left: The number of lives remaining (optional).
            
        Returns:
            True if the player has lost, False otherwise.
        """
        # For this implementation, we're only checking if all bricks are destroyed
        # as the lives system isn't fully defined in the design
        return bricks_destroyed < total_bricks and (
            max_lives is None or lives_left is None or lives_left <= 0
        )