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
            int: The current score.
        """
        return self._value

    def update(self, points: Union[int, float]) -> None:
        """Update the score by adding points.
        
        Args:
            points: Points to add to the score.
        """
        self._value += int(points)

    def is_win(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """Check if the player has won the game.
        
        Args:
            bricks_destroyed: Number of bricks that have been destroyed.
            total_bricks: Total number of bricks in the level.
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise.
        """
        return bricks_destroyed >= total_bricks

    def is_loss(self, bricks_destroyed: int, total_bricks: int, 
                balls_remaining: int) -> bool:
        """Check if the player has lost the game.
        
        Args:
            bricks_destroyed: Number of bricks that have been destroyed.
            total_bricks: Total number of bricks in the level.
            balls_remaining: Number of balls left to play.
            
        Returns:
            bool: True if no balls remain and not all bricks are destroyed,
                  False otherwise.
        """
        return balls_remaining <= 0 and not self.is_win(bricks_destroyed, total_bricks)