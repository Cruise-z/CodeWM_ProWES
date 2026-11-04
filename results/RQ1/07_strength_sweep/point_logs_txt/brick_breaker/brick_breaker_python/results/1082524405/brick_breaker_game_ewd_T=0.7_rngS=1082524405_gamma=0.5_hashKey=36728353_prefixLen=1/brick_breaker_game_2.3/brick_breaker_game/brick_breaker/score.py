"""Score tracking and win/loss conditions for the brick breaker game."""

from typing import List
from brick_breaker.brick import Brick


class Score:
    """Tracks the player's score and determines game win/loss conditions."""

    def __init__(self, initial_score: int = 0):
        """Initialize the score tracker.
        
        Args:
            initial_score: Starting score value.
        """
        self._score = initial_score

    @property
    def value(self) -> int:
        """Get the current score.
        
        Returns:
            int: The current score.
        """
        return self._score

    def update(self, bricks: List[Brick]) -> None:
        """Update the score based on destroyed bricks.
        
        Args:
            bricks: List of all bricks in the game.
        """
        # Calculate score from destroyed bricks
        destroyed_bricks = [brick for brick in bricks if brick.destroyed]
        points_from_destroyed = sum(brick.points for brick in destroyed_bricks)
        self._score += points_from_destroyed

    def check_win_condition(self, bricks: List[Brick]) -> bool:
        """Check if all bricks have been destroyed (win condition).
        
        Args:
            bricks: List of all bricks in the game.
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise.
        """
        return all(brick.destroyed for brick in bricks)

    def check_loss_condition(self, bricks: List[Brick]) -> bool:
        """Check if the game is lost (no bricks left to destroy).
        
        Args:
            bricks: List of all bricks in the game.
            
        Returns:
            bool: True if no bricks remain, False otherwise.
        """
        return len(bricks) == 0