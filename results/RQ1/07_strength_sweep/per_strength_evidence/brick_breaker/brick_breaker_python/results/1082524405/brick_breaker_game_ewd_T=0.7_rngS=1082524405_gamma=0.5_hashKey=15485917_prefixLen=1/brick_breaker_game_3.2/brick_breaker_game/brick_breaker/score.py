"""
Score tracking and win/loss conditions for the brick breaker game.

This module defines the Score class which handles scoring points
and determining game win/loss conditions.
"""

from typing import List
from .brick import Brick


class Score:
    """
    Represents the score in the brick breaker game.
    
    This class tracks the player's score and determines when the game
    has been won (all bricks destroyed) or lost (ball falls off screen).
    """

    def __init__(self) -> None:
        """Initialize a new Score instance."""
        self.points = 0
        self._bricks_destroyed = 0

    def update(self, bricks: List[Brick]) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks: List of all bricks in the game
        """
        # Count destroyed bricks and update score
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        
        # Only update if there are new destroyed bricks
        if destroyed_count > self._bricks_destroyed:
            # Award points for each destroyed brick
            points_earned = (destroyed_count - self._bricks_destroyed) * 10
            self.points += points_earned
            self._bricks_destroyed = destroyed_count

    def is_game_won(self, bricks: List[Brick]) -> bool:
        """
        Check if the game has been won.
        
        A game is won when all bricks have been destroyed.
        
        Args:
            bricks: List of all bricks in the game
            
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return all(brick.destroyed for brick in bricks)

    def reset(self) -> None:
        """Reset the score to zero."""
        self.points = 0
        self._bricks_destroyed = 0