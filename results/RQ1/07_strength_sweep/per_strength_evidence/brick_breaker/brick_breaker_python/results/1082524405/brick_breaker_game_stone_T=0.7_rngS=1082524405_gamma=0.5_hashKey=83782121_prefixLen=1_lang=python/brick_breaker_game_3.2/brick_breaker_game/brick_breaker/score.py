"""
Score tracking and game end conditions for the Brick Breaker game.

This module provides the Score class which manages the player's score
and determines win/loss conditions based on brick destruction.
"""

from typing import List
from .brick import Brick


class Score:
    """
    Manages the scoring system and game end conditions for the Brick Breaker game.
    
    This class tracks the player's score and determines when the game is won
    or lost based on the state of the bricks.
    """

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize a new Score instance.
        
        Args:
            initial_score (int): The starting score for the game (default: 0).
        """
        self._score = initial_score

    def update(self, bricks: List[Brick]) -> None:
        """
        Update the score based on destroyed bricks.
        
        This method calculates the total points from all destroyed bricks
        and adds them to the current score.
        
        Args:
            bricks (List[Brick]): A list of all bricks in the game.
        """
        for brick in bricks:
            if brick.is_destroyed():
                self._score += brick.get_points()

    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score.
        """
        return self._score

    def is_game_won(self, bricks: List[Brick]) -> bool:
        """
        Check if the game has been won.
        
        A game is won when all bricks have been destroyed.
        
        Args:
            bricks (List[Brick]): A list of all bricks in the game.
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise.
        """
        return all(brick.is_destroyed() for brick in bricks)

    def is_game_lost(self, bricks: List[Brick]) -> bool:
        """
        Check if the game has been lost.
        
        For this implementation, the game is considered lost when
        the ball falls below the paddle (not implemented here as
        the ball's behavior is outside the scope of this class).
        
        Args:
            bricks (List[Brick]): A list of all bricks in the game.
            
        Returns:
            bool: Always returns False in this basic implementation.
        """
        # In a more complete implementation, this would check if the ball
        # has fallen below the paddle or other loss conditions
        return False