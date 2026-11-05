"""Score and win/loss rules for the brick breaker game."""

from typing import List
from .brick import Brick


class Score:
    """Manages the score and win/loss conditions in the brick breaker game."""
    
    def __init__(self, initial_score: int = 0):
        """Initialize the score.
        
        Args:
            initial_score: Starting score value
        """
        self._score = initial_score
    
    def update(self, bricks: List[Brick]) -> None:
        """Update the score based on destroyed bricks.
        
        Args:
            bricks: List of all bricks in the game
        """
        destroyed_count = sum(1 for brick in bricks if brick.is_destroyed())
        self._score = destroyed_count * 10  # 10 points per brick
    
    def get_score(self) -> int:
        """Get the current score.
        
        Returns:
            Current score value
        """
        return self._score
    
    def is_win(self, bricks: List[Brick]) -> bool:
        """Check if the player has won the game.
        
        Args:
            bricks: List of all bricks in the game
            
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return all(brick.is_destroyed() for brick in bricks)
    
    def is_loss(self, bricks: List[Brick]) -> bool:
        """Check if the player has lost the game.
        
        Args:
            bricks: List of all bricks in the game
            
        Returns:
            True if no bricks are left, False otherwise
        """
        return len(bricks) == 0