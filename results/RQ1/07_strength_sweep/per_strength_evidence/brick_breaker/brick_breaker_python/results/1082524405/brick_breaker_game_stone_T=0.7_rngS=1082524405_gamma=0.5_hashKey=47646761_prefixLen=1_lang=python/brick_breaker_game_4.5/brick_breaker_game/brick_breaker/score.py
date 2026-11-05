"""
Score tracking and game end conditions for the Brick Breaker game.

This module manages the player's score and determines game win/lose conditions.
"""

from typing import List


class Score:
    """
    Tracks the player's score and game state in the Brick Breaker game.
    
    This class handles scoring points when bricks are destroyed and
    determines when the player has won or lost the game.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score: The starting score for the game (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        self._max_bricks = 0

    @property
    def score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The player's current score
        """
        return self._score

    @property
    def bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.
        
        Returns:
            int: Number of bricks that have been destroyed
        """
        return self._bricks_destroyed

    @property
    def max_bricks(self) -> int:
        """
        Get the total number of bricks in the game.
        
        Returns:
            int: Total number of bricks in the level
        """
        return self._max_bricks

    def set_total_bricks(self, count: int) -> None:
        """
        Set the total number of bricks in the game.
        
        Args:
            count: The total number of bricks to track
        """
        self._max_bricks = count

    def update(self, bricks: List[object]) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks: List of brick objects to check for destruction
        """
        # Count destroyed bricks and update score
        destroyed_count = sum(1 for brick in bricks if getattr(brick, 'destroyed', False))
        
        # Update the number of bricks destroyed
        self._bricks_destroyed = destroyed_count
        
        # Update score (10 points per brick)
        self._score = destroyed_count * 10

    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= self._max_bricks and self._max_bricks > 0

    def is_lose(self) -> bool:
        """
        Check if the player has lost the game.
        
        This would typically check if the ball has fallen below the paddle.
        For this implementation, we'll assume the game continues until all bricks
        are destroyed, so this always returns False.
        
        Returns:
            bool: Always False in this simplified implementation
        """
        return False