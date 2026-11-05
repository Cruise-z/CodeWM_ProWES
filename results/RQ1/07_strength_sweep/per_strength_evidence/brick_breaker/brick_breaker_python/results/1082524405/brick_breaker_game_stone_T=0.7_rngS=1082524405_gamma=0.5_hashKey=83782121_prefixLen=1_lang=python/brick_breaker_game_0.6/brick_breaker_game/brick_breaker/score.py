"""
Score tracking and game end conditions for the Brick Breaker game.

This module manages the player's score and determines win/loss conditions
based on the number of bricks destroyed.
"""

from typing import List


class Score:
    """
    Manages the scoring system and game end conditions for the Brick Breaker game.
    
    Tracks the player's score and determines when the game is won or lost
    based on the number of bricks destroyed.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score (int): The starting score. Defaults to 0.
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        self._total_bricks = 0

    @property
    def value(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score.
        """
        return self._score

    @property
    def bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.
        
        Returns:
            int: The number of bricks destroyed.
        """
        return self._bricks_destroyed

    @property
    def total_bricks(self) -> int:
        """
        Get the total number of bricks in the game.
        
        Returns:
            int: The total number of bricks.
        """
        return self._total_bricks

    def update(self, bricks: List) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks (List): List of brick objects in the game.
        """
        # Count destroyed bricks
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        
        # Update the count of destroyed bricks
        self._bricks_destroyed = destroyed_count
        
        # Calculate score based on destroyed bricks (10 points per brick)
        self._score = destroyed_count * 10
        
        # Update total bricks count if not already set
        if self._total_bricks == 0:
            self._total_bricks = len(bricks)

    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        Returns:
            bool: True if all bricks have been destroyed, False otherwise.
        """
        return self._bricks_destroyed >= self._total_bricks

    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.
        
        Note: In this implementation, loss condition is determined by 
        the game loop logic rather than this class, but the method is 
        included for completeness.
        
        Returns:
            bool: Always returns False in this implementation.
        """
        # Loss condition would typically be based on lives or ball falling
        # For now, we'll leave this as a placeholder
        return False