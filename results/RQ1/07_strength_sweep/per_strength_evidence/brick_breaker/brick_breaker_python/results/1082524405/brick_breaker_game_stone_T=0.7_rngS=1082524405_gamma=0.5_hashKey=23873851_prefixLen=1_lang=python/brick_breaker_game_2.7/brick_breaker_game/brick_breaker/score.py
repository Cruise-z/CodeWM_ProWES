"""Score tracking and win/loss conditions for the Brick Breaker game."""

from typing import List


class Score:
    """Tracks the player's score and determines game end conditions."""

    def __init__(self, initial_score: int = 0):
        """Initialize the score tracker.
        
        Args:
            initial_score: Starting score value
        """
        self._score = initial_score
        self._bricks_destroyed = 0

    def update(self, bricks_destroyed: int = 1) -> None:
        """Update the score based on destroyed bricks.
        
        Args:
            bricks_destroyed: Number of bricks destroyed in the last event
        """
        self._bricks_destroyed += bricks_destroyed
        # Each brick gives 10 points
        self._score += bricks_destroyed * 10

    def get_score(self) -> int:
        """Get the current score.
        
        Returns:
            The current score
        """
        return self._score

    def get_bricks_destroyed(self) -> int:
        """Get the total number of bricks destroyed.
        
        Returns:
            Number of bricks destroyed
        """
        return self._bricks_destroyed

    def is_win(self, total_bricks: int) -> bool:
        """Check if the player has won the game.
        
        Args:
            total_bricks: Total number of bricks in the level
            
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= total_bricks

    def is_loss(self, lives: int) -> bool:
        """Check if the player has lost the game.
        
        Args:
            lives: Current number of lives remaining
            
        Returns:
            True if no lives remain, False otherwise
        """
        return lives <= 0