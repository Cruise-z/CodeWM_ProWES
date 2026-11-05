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

    def update(self, bricks_destroyed: int) -> None:
        """Update the score based on destroyed bricks.
        
        Args:
            bricks_destroyed: Number of bricks destroyed in the current frame
        """
        self._bricks_destroyed += bricks_destroyed
        # Each brick gives 10 points
        self._score += bricks_destroyed * 10

    def get_score(self) -> int:
        """Get the current score.
        
        Returns:
            int: Current score
        """
        return self._score

    def get_bricks_destroyed(self) -> int:
        """Get the total number of bricks destroyed.
        
        Returns:
            int: Number of bricks destroyed
        """
        return self._bricks_destroyed

    def is_win(self, total_bricks: int) -> bool:
        """Check if the player has won the game.
        
        Args:
            total_bricks: Total number of bricks in the level
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= total_bricks

    def is_loss(self, ball_lost: bool) -> bool:
        """Check if the player has lost the game.
        
        Args:
            ball_lost: Whether the ball has been lost (player failed to hit it)
            
        Returns:
            bool: True if the ball was lost, False otherwise
        """
        # For this simple implementation, we assume loss when ball is lost
        return ball_lost