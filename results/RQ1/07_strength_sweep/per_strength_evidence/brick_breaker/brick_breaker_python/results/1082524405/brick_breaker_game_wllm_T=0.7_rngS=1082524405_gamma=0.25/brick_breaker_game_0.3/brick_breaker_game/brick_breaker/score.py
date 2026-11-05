"""
Score tracking and game end conditions for the Brick Breaker game.

This module handles the scoring system and determines when the game
should end based on win or loss conditions.
"""

from typing import List


class Score:
    """
    Manages the score and game end conditions for the Brick Breaker game.
    
    Tracks the player's score and determines if the game has been won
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
            
        # Update total bricks count if needed
        if self._total_bricks == 0:
            self._total_bricks = len(bricks)
            
    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score
        """
        return self._score
        
    def is_game_won(self) -> bool:
        """
        Check if the game has been won.
        
        Returns:
            bool: True if all bricks have been destroyed, False otherwise
        """
        return self._bricks_destroyed >= self._total_bricks
        
    def is_game_lost(self) -> bool:
        """
        Check if the game has been lost.
        
        Note: In this implementation, there's no losing condition,
        but this method is provided for future expansion.
        
        Returns:
            bool: Always returns False in this implementation
        """
        # Currently, there's no way to lose in this game
        # This method is here for potential future expansion
        return False