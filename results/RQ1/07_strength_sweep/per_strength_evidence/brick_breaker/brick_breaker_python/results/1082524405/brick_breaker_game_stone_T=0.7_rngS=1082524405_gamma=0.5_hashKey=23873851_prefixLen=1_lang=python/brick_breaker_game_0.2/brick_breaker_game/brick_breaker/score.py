"""
Score tracking and win/loss conditions for the Brick Breaker game.

This module provides the Score class which handles scoring logic,
checking win/loss conditions, and managing the player's score.
"""

from typing import List


class Score:
    """
    Manages the scoring system and win/loss conditions for the Brick Breaker game.
    
    This class tracks the player's score and determines when the game is won
    or lost based on the number of destroyed bricks.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score (int): The starting score, defaults to 0
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        self._total_bricks = 0
        
    def update(self, bricks: List['Brick']) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks (List[Brick]): List of all bricks in the game
        """
        # Count destroyed bricks
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        
        # Update score if bricks were destroyed since last update
        if destroyed_count > self._bricks_destroyed:
            # Each destroyed brick gives 10 points
            self._score += (destroyed_count - self._bricks_destroyed) * 10
            self._bricks_destroyed = destroyed_count
            
        # Update total bricks count
        self._total_bricks = len(bricks)
        
    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score
        """
        return self._score
        
    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        Returns:
            bool: True if all bricks have been destroyed, False otherwise
        """
        return self._total_bricks > 0 and self._bricks_destroyed >= self._total_bricks
        
    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.
        
        Note: In this implementation, loss condition is not defined yet
        as it would typically involve lives or ball loss tracking.
        
        Returns:
            bool: Always returns False in this basic implementation
        """
        # Basic implementation - no loss condition defined
        # In a full implementation, this might check for lives or ball loss
        return False