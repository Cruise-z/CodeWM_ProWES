"""
Score tracking and win/loss conditions for the Brick Breaker game.

This module manages the player's score and determines game end conditions
such as winning when all bricks are destroyed or losing when the ball is missed.
"""

from typing import List
from .brick import Brick


class Score:
    """
    Tracks the player's score and game state in the Brick Breaker game.
    
    This class manages scoring logic and determines when the player wins
    or loses based on brick destruction and ball behavior.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score: Starting score for the game (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        self._total_bricks = 0

    def update(self, bricks: List[Brick]) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks: List of all bricks in the game
        """
        # Count destroyed bricks and update score
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        if destroyed_count > self._bricks_destroyed:
            # Calculate points for newly destroyed bricks
            points_gained = 0
            for brick in bricks:
                if brick.destroyed and brick not in [b for b in bricks if not b.destroyed]:
                    points_gained += brick.points
            self._score += points_gained
            self._bricks_destroyed = destroyed_count

    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: Current score
        """
        return self._score

    def set_total_bricks(self, count: int) -> None:
        """
        Set the total number of bricks in the game.
        
        Args:
            count: Total number of bricks
        """
        self._total_bricks = count

    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= self._total_bricks

    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.
        
        Note: This method should be called when the ball is missed.
        In this implementation, we assume loss condition is handled elsewhere.
        
        Returns:
            bool: Always returns False in this basic implementation
        """
        # Loss condition would typically be checked when ball is missed
        # For now, we'll just return False as this is a simplified version
        return False