"""
Score tracking and game end conditions for the Brick Breaker game.

This module manages the player's score and determines win/loss conditions
based on the number of bricks destroyed.
"""

from typing import List
from .brick import Brick


class Score:
    """
    Tracks the player's score and game state in the Brick Breaker game.
    
    This class manages the score calculation and determines when the game
    has been won or lost based on brick destruction.
    """

    def __init__(self, bricks: List[Brick]):
        """
        Initialize a new Score instance.
        
        Args:
            bricks: List of Brick objects in the game
        """
        self._bricks = bricks
        self._points = 0
        self._total_bricks = len(bricks)
        self._destroyed_bricks = 0

    def update(self, brick: Brick) -> None:
        """
        Update the score when a brick is destroyed.
        
        Args:
            brick: The Brick object that was destroyed
        """
        if not brick.destroyed:
            brick.destroy()
            self._points += brick.points
            self._destroyed_bricks += 1

    def get_points(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score
        """
        return self._points

    def is_game_won(self) -> bool:
        """
        Check if all bricks have been destroyed.
        
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return self._destroyed_bricks >= self._total_bricks

    def is_game_lost(self) -> bool:
        """
        Check if the game is lost (no more lives).
        
        Note: This implementation assumes the game ends when all bricks
        are destroyed, but this method could be extended to handle lives.
        
        Returns:
            bool: Always returns False in this simplified version
        """
        # In a more complex implementation, this might check remaining lives
        return False