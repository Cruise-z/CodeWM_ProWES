"""
Score tracking and win/loss conditions for the brick breaker game.

This module manages the game score and determines win/loss states
based on brick destruction and ball loss.
"""

from typing import List
from .brick import Brick


class Score:
    """
    Manages the score and game state conditions for the brick breaker game.
    
    Tracks points earned by destroying bricks and determines if the player
    has won or lost the game.
    """
    
    def __init__(self, initial_score: int = 0):
        """
        Initialize the score tracker.
        
        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        
    def update(self, bricks: List[Brick]) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks: List of all bricks in the game
        """
        # Count destroyed bricks and update score
        destroyed_count = sum(1 for brick in bricks if brick.is_destroyed())
        if destroyed_count > self._bricks_destroyed:
            # Award points for each new destroyed brick
            points_earned = (destroyed_count - self._bricks_destroyed) * 10
            self._score += points_earned
            self._bricks_destroyed = destroyed_count
            
    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            Current score value
        """
        return self._score
        
    def is_win(self, bricks: List[Brick]) -> bool:
        """
        Check if all bricks have been destroyed (win condition).
        
        Args:
            bricks: List of all bricks in the game
            
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return all(brick.is_destroyed() for brick in bricks)
        
    def is_loss(self, bricks: List[Brick]) -> bool:
        """
        Check if the game is lost (no bricks remaining and ball is lost).
        
        This is a placeholder implementation as the actual loss condition
        would depend on ball behavior which is not fully defined in the design.
        For now, we assume loss when no bricks remain and ball is out of play.
        
        Args:
            bricks: List of all bricks in the game
            
        Returns:
            True if game is lost, False otherwise
        """
        # Placeholder logic - in a real implementation this would check
        # if the ball is out of bounds or lives are exhausted
        return not any(not brick.is_destroyed() for brick in bricks)