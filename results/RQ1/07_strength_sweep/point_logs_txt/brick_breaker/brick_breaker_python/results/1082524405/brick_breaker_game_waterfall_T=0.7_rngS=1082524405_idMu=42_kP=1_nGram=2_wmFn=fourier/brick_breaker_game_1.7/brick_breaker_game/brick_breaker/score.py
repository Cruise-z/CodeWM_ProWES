"""
Score tracking and win/loss conditions for the Brick Breaker game.

This module provides the Score class which manages the player's score
and determines game end conditions based on brick destruction.
"""

from typing import List


class Score:
    """
    Tracks the player's score and game state in the Brick Breaker game.
    
    The score keeps track of how many bricks have been destroyed and
    determines when the player wins by destroying all bricks.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score (int): Starting score value (default: 0).
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        self._total_bricks = 0

    def update(self, bricks: List[object]) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks (List[object]): List of brick objects to check for destruction.
        """
        # Count destroyed bricks
        destroyed_count = sum(1 for brick in bricks if hasattr(brick, 'is_destroyed_state') and brick.is_destroyed_state())
        
        # Update score if bricks were destroyed
        if destroyed_count > self._bricks_destroyed:
            # Calculate points based on number of bricks destroyed
            points_earned = (destroyed_count - self._bricks_destroyed) * 10
            self._score += points_earned
            self._bricks_destroyed = destroyed_count

    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score.
        """
        return self._score

    def set_score(self, score: int) -> None:
        """
        Set the score to a specific value.
        
        Args:
            score (int): New score value.
        """
        self._score = score

    def increment_score(self, points: int) -> None:
        """
        Add points to the current score.
        
        Args:
            points (int): Points to add to the score.
        """
        self._score += points

    def is_game_won(self, bricks: List[object]) -> bool:
        """
        Check if the player has won the game.
        
        The player wins when all bricks have been destroyed.
        
        Args:
            bricks (List[object]): List of brick objects to check.
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise.
        """
        if not bricks:
            return True
            
        # Check if all bricks are destroyed
        for brick in bricks:
            if hasattr(brick, 'is_destroyed_state') and not brick.is_destroyed_state():
                return False
        return True

    def is_game_lost(self, bricks: List[object]) -> bool:
        """
        Check if the player has lost the game.
        
        For this implementation, we assume the game is lost when all
        bricks are destroyed and the ball has gone past the paddle.
        However, since this logic isn't fully specified in the design,
        we'll return False here unless additional loss conditions are added.
        
        Args:
            bricks (List[object]): List of brick objects to check.
            
        Returns:
            bool: Always returns False in this basic implementation.
        """
        # In this basic implementation, we don't have a loss condition
        # beyond completing the level, but this could be extended
        return False

    def reset(self) -> None:
        """
        Reset the score and brick counters.
        """
        self._score = 0
        self._bricks_destroyed = 0
        self._total_bricks = 0

    def set_total_bricks(self, count: int) -> None:
        """
        Set the total number of bricks in the game.
        
        Args:
            count (int): Total number of bricks.
        """
        self._total_bricks = count

    def get_bricks_destroyed(self) -> int:
        """
        Get the number of bricks that have been destroyed.
        
        Returns:
            int: Number of destroyed bricks.
        """
        return self._bricks_destroyed

    def get_total_bricks(self) -> int:
        """
        Get the total number of bricks in the game.
        
        Returns:
            int: Total number of bricks.
        """
        return self._total_bricks