"""
Score tracking and game end conditions for the Brick Breaker game.

This module provides the Score class which handles scoring logic,
win/loss conditions, and game state management based on score.
"""

from typing import List


class Score:
    """
    Manages the score and game end conditions for the Brick Breaker game.
    
    This class tracks the player's score, determines win/loss conditions,
    and provides methods to update the score based on game events.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score (int): The starting score, defaults to 0
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        self._max_bricks = 0
        
    def update(self, bricks: List['Brick']) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks (List[Brick]): List of all bricks in the game
        """
        # Count destroyed bricks
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        
        # Update score if bricks were destroyed
        if destroyed_count > self._bricks_destroyed:
            # Simple scoring: 10 points per brick
            points_earned = (destroyed_count - self._bricks_destroyed) * 10
            self._score += points_earned
            self._bricks_destroyed = destroyed_count
            
    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score
        """
        return self._score
        
    def set_max_bricks(self, count: int) -> None:
        """
        Set the maximum number of bricks in the game.
        
        Args:
            count (int): Total number of bricks
        """
        self._max_bricks = count
        
    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return self._max_bricks > 0 and self._bricks_destroyed >= self._max_bricks
        
    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.
        
        Returns:
            bool: Currently always returns False as loss condition not defined
        """
        # Loss condition could be added later (e.g., ball falls below paddle)
        return False