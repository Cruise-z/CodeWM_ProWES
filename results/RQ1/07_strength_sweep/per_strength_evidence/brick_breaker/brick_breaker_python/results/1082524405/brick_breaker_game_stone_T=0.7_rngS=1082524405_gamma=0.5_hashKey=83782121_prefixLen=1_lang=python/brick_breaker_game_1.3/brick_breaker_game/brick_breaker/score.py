"""
Score tracking and game end conditions for the Brick Breaker game.

This module handles the scoring system and determines when the game
should end based on win/lose conditions.
"""

from typing import List
from .brick import Brick


class Score:
    """
    Manages the score and game end conditions for the Brick Breaker game.
    
    This class tracks the player's score and determines when the game
    has been won or lost based on the number of bricks destroyed.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score: The starting score for the game
        """
        self._score = initial_score
        self._bricks_destroyed = 0

    @property
    def value(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score
        """
        return self._score

    @property
    def bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.
        
        Returns:
            int: Number of bricks destroyed
        """
        return self._bricks_destroyed

    def update(self, bricks: List[Brick]) -> None:
        """
        Update the score based on destroyed bricks.
        
        This method calculates the total points from all destroyed bricks
        and updates the score accordingly.
        
        Args:
            bricks: List of all bricks in the game
        """
        # Count destroyed bricks and calculate total points
        destroyed_count = 0
        total_points = 0
        
        for brick in bricks:
            if brick.destroyed:
                destroyed_count += 1
                total_points += brick.points
                
        # Update internal counters
        self._bricks_destroyed = destroyed_count
        self._score = total_points

    def is_game_won(self, total_bricks: int) -> bool:
        """
        Check if the game has been won.
        
        A game is considered won when all bricks have been destroyed.
        
        Args:
            total_bricks: Total number of bricks in the game
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= total_bricks

    def is_game_lost(self) -> bool:
        """
        Check if the game has been lost.
        
        For this simple implementation, the game is lost when the ball
        goes below the paddle (not implemented here).
        
        Returns:
            bool: Always returns False in this basic implementation
        """
        # In a more complex implementation, this would check if the ball
        # has gone past the paddle (e.g., missed by the player)
        # For now, we assume the game continues until all bricks are destroyed
        return False