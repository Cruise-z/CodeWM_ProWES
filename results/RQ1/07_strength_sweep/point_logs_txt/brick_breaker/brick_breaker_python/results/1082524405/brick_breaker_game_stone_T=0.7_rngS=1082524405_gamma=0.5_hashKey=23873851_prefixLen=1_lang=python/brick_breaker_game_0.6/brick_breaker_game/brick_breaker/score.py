"""
Score tracking and win/loss conditions for the Brick Breaker game.

This module contains the Score class which manages the player's score
and determines game win/loss conditions.
"""

from typing import List


class Score:
    """
    Manages the score and game state for the Brick Breaker game.
    
    Tracks points earned by destroying bricks and determines
    when the player has won or lost the game.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        self._total_bricks = 0

    def update(self, bricks: List['Brick']) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks: List of all bricks in the game
        """
        # Count destroyed bricks
        destroyed_count = sum(1 for brick in bricks if brick.is_destroyed())
        
        # Update score if new bricks were destroyed
        if destroyed_count > self._bricks_destroyed:
            # Award points for each destroyed brick (10 points per brick)
            points_earned = (destroyed_count - self._bricks_destroyed) * 10
            self._score += points_earned
            self._bricks_destroyed = destroyed_count

    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            The current score value
        """
        return self._score

    def set_total_bricks(self, total: int) -> None:
        """
        Set the total number of bricks in the game.
        
        Args:
            total: Total number of bricks
        """
        self._total_bricks = total

    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        Returns:
            True if all bricks have been destroyed, False otherwise
        """
        return self._bricks_destroyed >= self._total_bricks

    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.
        
        Note: This implementation assumes loss condition is handled elsewhere
        (e.g., ball falling below paddle).
        
        Returns:
            False by default as loss condition is not defined in this module
        """
        # Loss condition would typically be checked elsewhere in game logic
        # such as when ball falls below paddle
        return False