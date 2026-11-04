"""
Score module for the Brick Breaker game.

This module defines the Score class which manages the game's scoring system
and determines win/loss conditions based on brick destruction.
"""

from typing import List


class Score:
    """
    Represents the scoring system in the Brick Breaker game.

    The score keeps track of points earned by destroying bricks and determines
    whether the player has won or lost the game based on the number of destroyed bricks.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize a new Score instance.

        Args:
            initial_score (int): The starting score. Defaults to 0.
        """
        self._current_score = initial_score
        self._bricks_destroyed = 0
        self._total_bricks = 0

    @property
    def current_score(self) -> int:
        """Get the current score."""
        return self._current_score

    @property
    def bricks_destroyed(self) -> int:
        """Get the number of bricks that have been destroyed."""
        return self._bricks_destroyed

    @property
    def total_bricks(self) -> int:
        """Get the total number of bricks in the game."""
        return self._total_bricks

    def update(self, bricks: List[object]) -> None:
        """
        Update the score based on the current state of bricks.

        Args:
            bricks (List[object]): List of brick objects in the game.
        """
        # Count destroyed bricks
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        
        # Update the count of destroyed bricks
        self._bricks_destroyed = destroyed_count
        
        # Update total bricks count if not already set
        if self._total_bricks == 0:
            self._total_bricks = len(bricks)
        
        # Calculate score based on destroyed bricks
        # Each brick destroyed gives 10 points
        self._current_score = destroyed_count * 10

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

        Note: In this basic implementation, there's no loss condition
        other than running out of lives, which isn't implemented here.

        Returns:
            bool: Always returns False in this basic implementation.
        """
        return False