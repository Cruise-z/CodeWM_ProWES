"""
Score tracking and game end conditions for the Brick Breaker game.

This module handles the scoring system and determines when the game
should end based on win or loss conditions.
"""

from typing import List
from .brick import Brick


class Score:
    """
    Tracks the player's score and game end conditions.
    
    The Score class manages the current score, tracks destroyed bricks,
    and determines if the player has won or lost the game.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score (int): The starting score for the game.
        """
        self._score = initial_score
        self._bricks_destroyed = 0

    @property
    def value(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score.
        """
        return self._score

    @property
    def bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.
        
        Returns:
            int: The number of bricks that have been destroyed.
        """
        return self._bricks_destroyed

    def update(self, bricks: List[Brick]) -> None:
        """
        Update the score based on destroyed bricks.
        
        This method calculates the total points from all destroyed bricks
        and updates the internal score accordingly.
        
        Args:
            bricks (List[Brick]): List of all bricks in the game.
        """
        # Count destroyed bricks and calculate points
        destroyed_count = 0
        total_points = 0
        
        for brick in bricks:
            if brick.destroyed:
                destroyed_count += 1
                total_points += brick.points
        
        # Update score if there are new destroyed bricks
        if destroyed_count > self._bricks_destroyed:
            self._score += total_points
            self._bricks_destroyed = destroyed_count

    def check_win_condition(self, bricks: List[Brick]) -> bool:
        """
        Check if all bricks have been destroyed (win condition).
        
        Args:
            bricks (List[Brick]): List of all bricks in the game.
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise.
        """
        return all(brick.destroyed for brick in bricks)

    def check_loss_condition(self, bricks: List[Brick]) -> bool:
        """
        Check if the game is lost (no bricks left to destroy).
        
        Args:
            bricks (List[Brick]): List of all bricks in the game.
            
        Returns:
            bool: True if no bricks remain, False otherwise.
        """
        return len(bricks) == 0