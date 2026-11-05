"""Score tracking and win/loss conditions for the Brick Breaker game."""

from typing import Optional


class Score:
    """Tracks the player's score and determines game end conditions."""
    
    def __init__(self, initial_score: int = 0):
        """Initialize the score tracker.
        
        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._max_score = 0
    
    @property
    def value(self) -> int:
        """Get the current score.
        
        Returns:
            int: Current score value
        """
        return self._score
    
    @property
    def max_score(self) -> int:
        """Get the maximum possible score.
        
        Returns:
            int: Maximum possible score
        """
        return self._max_score
    
    def update(self, points: int, max_points: Optional[int] = None) -> None:
        """Update the score by adding points.
        
        Args:
            points: Points to add to the current score
            max_points: Optional maximum score value (default: None)
        """
        self._score += points
        if max_points is not None:
            self._max_score = max_points
    
    def is_win(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """Determine if the player has won the game.
        
        Args:
            bricks_destroyed: Number of bricks destroyed
            total_bricks: Total number of bricks in the game
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return bricks_destroyed >= total_bricks
    
    def is_loss(self, lives: int) -> bool:
        """Determine if the player has lost the game.
        
        Args:
            lives: Current number of lives remaining
            
        Returns:
            bool: True if no lives remain, False otherwise
        """
        return lives <= 0