"""
Score tracking and game end conditions for the Brick Breaker game.

This module manages the player's score and determines win/loss conditions
based on the number of bricks destroyed.
"""

from typing import List
from brick_breaker.brick import Brick


class Score:
    """
    Manages the player's score and game end conditions.

    Tracks points earned from destroying bricks and determines if the player
    has won or lost the game.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize a new Score instance.

        Args:
            initial_score (int): The starting score. Defaults to 0.
        """
        self._current_score = initial_score

    @property
    def current_score(self) -> int:
        """
        Get the current score.

        Returns:
            int: The player's current score.
        """
        return self._current_score

    def update(self, bricks: List[Brick]) -> None:
        """
        Update the score based on destroyed bricks.

        Args:
            bricks (List[Brick]): List of all bricks in the game.
        """
        # Calculate points from destroyed bricks
        points_from_destroyed = sum(brick.points for brick in bricks if brick.is_destroyed)
        
        # Add points to current score
        self._current_score += points_from_destroyed

    def has_won(self, bricks: List[Brick]) -> bool:
        """
        Check if the player has won the game.

        The player wins when all bricks have been destroyed.

        Args:
            bricks (List[Brick]): List of all bricks in the game.

        Returns:
            bool: True if all bricks are destroyed, False otherwise.
        """
        return all(brick.is_destroyed for brick in bricks)

    def has_lost(self, bricks: List[Brick]) -> bool:
        """
        Check if the player has lost the game.

        For this implementation, the player loses if no bricks remain
        (which would mean they've won), but in a full implementation
        this could check for lives or other loss conditions.

        Args:
            bricks (List[Brick]): List of all bricks in the game.

        Returns:
            bool: Always returns False in this simplified version.
        """
        # In a more complex game, this might check for lives or ball loss
        # For now, we'll consider losing only when all bricks are gone (win condition)
        return False