"""Score tracking and game end conditions for the Brick Breaker game."""

from typing import List


class Score:
    """Tracks the player's score and determines game win/loss conditions."""
    
    def __init__(self, initial_score: int = 0):
        """Initialize the score tracker.
        
        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        
    def update(self, bricks_destroyed: int = 0, points: int = 0) -> None:
        """Update the score based on destroyed bricks and awarded points.
        
        Args:
            bricks_destroyed: Number of bricks destroyed in the last update
            points: Points awarded for the last action
        """
        self._bricks_destroyed += bricks_destroyed
        self._score += points
        
    def get_score(self) -> int:
        """Get the current score.
        
        Returns:
            The current score value
        """
        return self._score
        
    def get_bricks_destroyed(self) -> int:
        """Get the total number of bricks destroyed.
        
        Returns:
            The count of destroyed bricks
        """
        return self._bricks_destroyed
        
    def is_win(self, total_bricks: int) -> bool:
        """Check if the player has won the game.
        
        A win occurs when all bricks have been destroyed.
        
        Args:
            total_bricks: Total number of bricks in the game
            
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= total_bricks
        
    def is_loss(self, lives: int) -> bool:
        """Check if the player has lost the game.
        
        A loss occurs when the player runs out of lives.
        
        Args:
            lives: Current number of lives remaining
            
        Returns:
            True if no lives remain, False otherwise
        """
        return lives <= 0