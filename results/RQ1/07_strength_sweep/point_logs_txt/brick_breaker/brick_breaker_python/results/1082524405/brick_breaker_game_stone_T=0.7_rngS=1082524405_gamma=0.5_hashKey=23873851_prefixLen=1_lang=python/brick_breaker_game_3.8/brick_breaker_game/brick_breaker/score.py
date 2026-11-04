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

    @property
    def value(self) -> int:
        """Get the current score.
        
        Returns:
            int: Current score
        """
        return self._score

    @property
    def bricks_destroyed(self) -> int:
        """Get the number of bricks destroyed.
        
        Returns:
            int: Number of bricks destroyed
        """
        return self._bricks_destroyed

    def update(self, bricks: List['Brick']) -> None:
        """Update the score based on destroyed bricks.
        
        Args:
            bricks: List of all bricks in the game
        """
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        self._bricks_destroyed = destroyed_count
        # Simple scoring: 10 points per brick
        self._score = destroyed_count * 10

    def is_win(self, total_bricks: int) -> bool:
        """Check if the player has won the game.
        
        Args:
            total_bricks: Total number of bricks in the game
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= total_bricks

    def is_loss(self) -> bool:
        """Check if the player has lost the game.
        
        Returns:
            bool: Currently always returns False as there's no ball loss logic
        """
        # In this simplified version, there's no loss condition
        # A real implementation might check if the ball falls below paddle
        return False