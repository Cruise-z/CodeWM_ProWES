"""
Score tracking and game end conditions for the Brick Breaker game.

This module manages the player's score and determines win/loss conditions.
"""

from typing import List


class Score:
    """
    Tracks the player's score and game state in the Brick Breaker game.
    
    This class handles scoring logic and determines when the game is won or lost.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score: The starting score for the game (default: 0)
        """
        self._current_score = initial_score
        self._bricks_destroyed = 0
        self._total_bricks = 0

    def update(self, points: int) -> None:
        """
        Update the score by adding points.
        
        Args:
            points: The number of points to add to the current score
        """
        self._current_score += points

    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            The current score
        """
        return self._current_score

    def increment_bricks_destroyed(self) -> None:
        """
        Increment the count of destroyed bricks.
        """
        self._bricks_destroyed += 1

    def set_total_bricks(self, count: int) -> None:
        """
        Set the total number of bricks in the level.
        
        Args:
            count: Total number of bricks in the level
        """
        self._total_bricks = count

    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        Returns:
            True if all bricks have been destroyed, False otherwise
        """
        return self._bricks_destroyed >= self._total_bricks

    def is_loss(self, lives: int) -> bool:
        """
        Check if the player has lost the game.
        
        Args:
            lives: Current number of lives remaining
            
        Returns:
            True if the player has no lives left, False otherwise
        """
        return lives <= 0