"""
Score tracking and game end conditions for the Brick Breaker game.

This module defines the Score class which handles scoring logic,
win/loss conditions, and game state management.
"""

from typing import List


class Score:
    """
    Represents the score tracking system for the Brick Breaker game.
    
    This class manages the player's score, tracks destroyed bricks,
    and determines game win/lose conditions.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize a new score tracker.
        
        Args:
            initial_score: Starting score value (default: 0)
        """
        self._points = initial_score
        self._bricks_destroyed = 0
        self._max_bricks = 0

    @property
    def points(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score
        """
        return self._points

    @property
    def bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.
        
        Returns:
            int: Number of bricks destroyed
        """
        return self._bricks_destroyed

    @property
    def max_bricks(self) -> int:
        """
        Get the total number of bricks in the game.
        
        Returns:
            int: Total number of bricks
        """
        return self._max_bricks

    def set_total_bricks(self, count: int) -> None:
        """
        Set the total number of bricks in the game.
        
        Args:
            count: Total number of bricks
        """
        self._max_bricks = count

    def update(self, bricks: List['Brick']) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks: List of all bricks in the game
        """
        # Count destroyed bricks
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        
        # Update score if bricks were destroyed
        if destroyed_count > self._bricks_destroyed:
            # Award points for each destroyed brick
            points_earned = (destroyed_count - self._bricks_destroyed) * 10
            self._points += points_earned
            self._bricks_destroyed = destroyed_count

    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= self._max_bricks

    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.
        
        Returns:
            bool: True if no bricks remain but game isn't won, False otherwise
        """
        # Loss condition would typically involve lives or ball loss
        # For simplicity in this implementation, we'll focus on win condition
        # In a full implementation, this might check remaining lives
        return False  # Placeholder for future implementation

    def reset(self) -> None:
        """
        Reset the score to initial values.
        """
        self._points = 0
        self._bricks_destroyed = 0
        self._max_bricks = 0