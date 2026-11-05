"""
Score tracking and game end conditions for the brick breaker game.

This module provides the Score class to manage the player's score
and determine win/loss conditions based on brick destruction.
"""

from typing import List


class Score:
    """
    Tracks the player's score and game end conditions.
    
    The score increases when bricks are destroyed and determines
    whether the player has won or lost the game.
    """

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize the score tracker.
        
        Args:
            initial_score: Starting score (default: 0)
        """
        self._current_score = initial_score
        self._bricks_destroyed = 0
        self._total_bricks = 0
        
    def update(self, bricks: List['Brick']) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks: List of all bricks in the game
        """
        # Count destroyed bricks
        destroyed_count = sum(1 for brick in bricks if brick.is_destroyed())
        
        # Only update if there's a change
        if destroyed_count > self._bricks_destroyed:
            # Calculate points from newly destroyed bricks
            points_gained = sum(brick.get_points() for brick in bricks 
                               if brick.is_destroyed() and not self._is_brick_previously_destroyed(brick))
            
            self._current_score += points_gained
            self._bricks_destroyed = destroyed_count
            
    def _is_brick_previously_destroyed(self, brick: 'Brick') -> bool:
        """
        Check if a brick was already counted in previous updates.
        
        Args:
            brick: Brick to check
            
        Returns:
            True if the brick was previously destroyed, False otherwise
        """
        # In this simple implementation, we assume all bricks are tracked
        # In a more complex system, this might track brick states separately
        return brick.is_destroyed()
        
    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            The player's current score
        """
        return self._current_score
        
    def set_total_bricks(self, count: int) -> None:
        """
        Set the total number of bricks in the game.
        
        Args:
            count: Total number of bricks
        """
        self._total_bricks = count
        
    def is_winner(self) -> bool:
        """
        Check if the player has won the game.
        
        Returns:
            True if all bricks have been destroyed, False otherwise
        """
        return self._total_bricks > 0 and self._bricks_destroyed >= self._total_bricks
        
    def is_loser(self) -> bool:
        """
        Check if the player has lost the game.
        
        For this implementation, there's no losing condition other than
        not winning, but this method exists for consistency with game rules.
        
        Returns:
            Always returns False in this basic implementation
        """
        return False
        
    def reset(self) -> None:
        """
        Reset the score to initial values.
        """
        self._current_score = 0
        self._bricks_destroyed = 0
        self._total_bricks = 0