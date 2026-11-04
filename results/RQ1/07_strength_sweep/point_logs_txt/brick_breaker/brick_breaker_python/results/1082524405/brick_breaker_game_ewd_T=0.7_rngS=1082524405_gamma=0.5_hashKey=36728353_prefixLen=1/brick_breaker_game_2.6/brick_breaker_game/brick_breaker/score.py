"""Score and win/loss rules for the brick breaker game."""

from typing import List
from brick_breaker.brick import Brick


class Score:
    """Manages the score and win/loss conditions for the brick breaker game."""
    
    def __init__(self, initial_score: int = 0):
        """Initialize the score manager.
        
        Args:
            initial_score: The starting score value
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        
    def update(self, bricks: List[Brick]) -> None:
        """Update the score based on destroyed bricks.
        
        Args:
            bricks: List of all bricks in the game
        """
        destroyed_count = sum(1 for brick in bricks if brick.is_destroyed())
        if destroyed_count > self._bricks_destroyed:
            # Award points for each new destroyed brick
            points_earned = (destroyed_count - self._bricks_destroyed) * 10
            self._score += points_earned
            self._bricks_destroyed = destroyed_count
            
    def get_score(self) -> int:
        """Get the current score.
        
        Returns:
            int: Current score value
        """
        return self._score
        
    def is_game_won(self, total_bricks: int) -> bool:
        """Check if the game has been won.
        
        Args:
            total_bricks: Total number of bricks in the game
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= total_bricks
        
    def reset(self) -> None:
        """Reset the score and destroyed brick count."""
        self._score = 0
        self._bricks_destroyed = 0