"""
Score tracking and game end conditions for the Brick Breaker game.

This module manages the player's score and determines win/loss conditions
based on the number of bricks destroyed.
"""

from typing import List


class Score:
    """
    Tracks the player's score and game state in the Brick Breaker game.
    
    This class handles score updates, win/loss conditions, and game status
    based on brick destruction progress.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score (int): Starting score, defaults to 0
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
        
        # Update if there's a change
        if destroyed_count != self._bricks_destroyed:
            self._bricks_destroyed = destroyed_count
            # Simple scoring: 10 points per brick destroyed
            self._score = self._bricks_destroyed * 10
            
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
            count (int): Total number of bricks
        """
        self._total_bricks = count
        
    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return self._total_bricks > 0 and self._bricks_destroyed >= self._total_bricks
        
    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.
        
        Returns:
            bool: Always returns False for this implementation
        """
        # In this basic implementation, loss condition is not defined
        # It could be based on lives or ball falling off screen
        return False