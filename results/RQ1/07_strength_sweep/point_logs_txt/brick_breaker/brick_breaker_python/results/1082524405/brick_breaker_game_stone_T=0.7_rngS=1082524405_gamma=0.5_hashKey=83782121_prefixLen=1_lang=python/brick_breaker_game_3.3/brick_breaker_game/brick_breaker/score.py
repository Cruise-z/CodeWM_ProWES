"""
Score tracking for the Brick Breaker game.

This module defines the Score class which manages the player's score
and determines win/loss conditions.
"""

from typing import Optional


class Score:
    """
    Manages the score and game state for the Brick Breaker game.
    
    This class tracks the player's score and determines when the game
    has been won or lost based on brick destruction and ball loss.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score (int): The starting score. Defaults to 0.
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        self._total_bricks = 0

    def update(self, points: int) -> None:
        """
        Update the score by adding points.
        
        Args:
            points (int): The number of points to add to the score.
        """
        self._score += points

    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score.
        """
        return self._score

    def increment_bricks_destroyed(self) -> None:
        """
        Increment the count of destroyed bricks.
        """
        self._bricks_destroyed += 1

    def get_bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.
        
        Returns:
            int: The number of bricks destroyed.
        """
        return self._bricks_destroyed

    def set_total_bricks(self, total: int) -> None:
        """
        Set the total number of bricks in the level.
        
        Args:
            total (int): The total number of bricks.
        """
        self._total_bricks = total

    def get_total_bricks(self) -> int:
        """
        Get the total number of bricks in the level.
        
        Returns:
            int: The total number of bricks.
        """
        return self._total_bricks

    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        The player wins when all bricks have been destroyed.
        
        Returns:
            bool: True if all bricks are destroyed, False otherwise.
        """
        return self._total_bricks > 0 and self._bricks_destroyed >= self._total_bricks

    def is_loss(self, balls_remaining: int) -> bool:
        """
        Check if the player has lost the game.
        
        The player loses when there are no more balls remaining.
        
        Args:
            balls_remaining (int): The number of balls left in the game.
            
        Returns:
            bool: True if no balls remain, False otherwise.
        """
        return balls_remaining <= 0

    def reset(self) -> None:
        """
        Reset the score and brick counts.
        """
        self._score = 0
        self._bricks_destroyed = 0
        self._total_bricks = 0