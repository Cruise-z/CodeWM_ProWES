"""Score tracking and win/loss conditions for the brick breaker game."""

from typing import List
from brick_breaker.brick import Brick


class Score:
    """Tracks the player's score and determines game end conditions."""

    def __init__(self, initial_score: int = 0):
        """Initialize the score tracker.
        
        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0

    @property
    def value(self) -> int:
        """Get the current score.
        
        Returns:
            int: Current score value
        """
        return self._score

    @property
    def bricks_destroyed(self) -> int:
        """Get the number of bricks destroyed.
        
        Returns:
            int: Number of bricks destroyed
        """
        return self._bricks_destroyed

    def update(self, bricks: List[Brick]) -> None:
        """Update the score based on destroyed bricks.
        
        Args:
            bricks: List of all bricks in the game
        """
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        if destroyed_count > self._bricks_destroyed:
            # Award points for each new destroyed brick
            points_earned = (destroyed_count - self._bricks_destroyed) * 10
            self._score += points_earned
            self._bricks_destroyed = destroyed_count

    def has_won(self, bricks: List[Brick]) -> bool:
        """Check if the player has won the game.
        
        Args:
            bricks: List of all bricks in the game
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return all(brick.destroyed for brick in bricks)

    def reset(self) -> None:
        """Reset the score and brick count."""
        self._score = 0
        self._bricks_destroyed = 0