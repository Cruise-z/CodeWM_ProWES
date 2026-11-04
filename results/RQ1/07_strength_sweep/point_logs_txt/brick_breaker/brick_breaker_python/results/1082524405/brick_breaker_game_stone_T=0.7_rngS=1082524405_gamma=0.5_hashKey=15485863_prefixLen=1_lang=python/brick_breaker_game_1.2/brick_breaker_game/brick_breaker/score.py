"""
Score tracking and game end conditions for the brick breaker game.

This module manages the player's score and determines win/loss conditions
based on brick destruction and ball loss.
"""

from typing import Optional


class Score:
    """
    Manages the player's score and game end conditions.
    
    Tracks points earned by destroying bricks and determines when the player wins
    or loses the game.
    """
    
    def __init__(self, initial_score: int = 0):
        """
        Initialize the score tracker.
        
        Args:
            initial_score (int): Starting score value (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        self._max_bricks = 0
        
    def update(self, points: int = 10) -> None:
        """
        Update the score by adding points.
        
        Args:
            points (int): Points to add to the score (default: 10)
        """
        self._score += points
        self._bricks_destroyed += 1
        
    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score
        """
        return self._score
        
    def get_bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.
        
        Returns:
            int: Number of bricks destroyed
        """
        return self._bricks_destroyed
        
    def set_total_bricks(self, count: int) -> None:
        """
        Set the total number of bricks in the level.
        
        Args:
            count (int): Total number of bricks in the level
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
        
        This would typically be determined by other game logic (e.g., ball falling),
        but this method provides a placeholder for future implementation.
        
        Returns:
            bool: Placeholder returning False as loss condition isn't handled here
        """
        # Loss condition would be handled elsewhere in the game loop
        # This is a placeholder for potential future implementation
        return False
        
    def reset(self) -> None:
        """
        Reset the score and brick counters.
        """
        self._score = 0
        self._bricks_destroyed = 0
        self._max_bricks = 0