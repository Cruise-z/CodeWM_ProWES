"""Score tracking and win/loss rules for the brick breaker game."""

from typing import Union


class Score:
    """Tracks the score and determines game end conditions."""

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

    def is_win(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """Check if the player has won the game.
        
        Args:
            bricks_destroyed: Number of bricks that have been destroyed.
            total_bricks: Total number of bricks in the game.
            
        Returns:
            True if all bricks have been destroyed, False otherwise.
        """
        return bricks_destroyed >= total_bricks

    def is_loss(self, balls_lost: int, max_balls: int) -> bool:
        """Check if the player has lost the game.
        
        Args:
            balls_lost: Number of balls that have been lost.
            max_balls: Maximum allowed balls before game over.
            
        Returns:
            True if the maximum number of balls has been lost, False otherwise.
        """
        return balls_lost >= max_balls