"""Score tracking and win/loss conditions for the Brick Breaker game."""

from typing import List


class Score:
    """Tracks the player's score and determines game end conditions."""
    
    def __init__(self, initial_score: int = 0) -> None:
        """Initialize the score tracker.
        
        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        
    def update(self, points: int = 10) -> None:
        """Increase the score by the specified amount.
        
        Args:
            points: Points to add to the score (default: 10)
        """
        self._score += points
        self._bricks_destroyed += 1
        
    def get_score(self) -> int:
        """Get the current score.
        
        Returns:
            The current score value
        """
        return self._score
        
    def get_bricks_destroyed(self) -> int:
        """Get the number of bricks destroyed.
        
        Returns:
            Number of bricks destroyed
        """
        return self._bricks_destroyed
        
    def is_winner(self, total_bricks: int) -> bool:
        """Check if the player has won the game.
        
        A player wins when all bricks are destroyed.
        
        Args:
            total_bricks: Total number of bricks in the game
            
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= total_bricks
        
    def is_loser(self, lives: int) -> bool:
        """Check if the player has lost the game.
        
        A player loses when they run out of lives.
        
        Args:
            lives: Current number of lives remaining
            
        Returns:
            True if no lives remain, False otherwise
        """
        return lives <= 0