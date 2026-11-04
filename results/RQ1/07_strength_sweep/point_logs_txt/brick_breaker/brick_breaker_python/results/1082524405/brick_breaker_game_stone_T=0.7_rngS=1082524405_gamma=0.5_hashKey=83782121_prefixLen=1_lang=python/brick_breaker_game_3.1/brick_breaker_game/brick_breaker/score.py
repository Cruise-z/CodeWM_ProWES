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
    or lost based on brick destruction and ball life count.
    """

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize a new Score instance.
        
        Args:
            initial_score (int): The starting score for the game (default: 0).
        """
        self._score = initial_score
        self._lives = 3

    def add_points(self, points: int) -> None:
        """
        Add points to the current score.
        
        Args:
            points (int): The number of points to add.
        """
        self._score += points

    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score.
        """
        return self._score

    def lose_life(self) -> None:
        """
        Decrease the player's lives by one.
        """
        self._lives -= 1

    def get_lives(self) -> int:
        """
        Get the remaining lives.
        
        Returns:
            int: The number of remaining lives.
        """
        return self._lives

    def is_game_over(self) -> bool:
        """
        Check if the game is over (no lives remaining).
        
        Returns:
            bool: True if the game is over, False otherwise.
        """
        return self._lives <= 0

    def is_win(self, bricks: List[Brick]) -> bool:
        """
        Check if the player has won (all bricks destroyed).
        
        Args:
            bricks (List[Brick]): List of all bricks in the game.
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise.
        """
        return all(brick.is_destroyed() for brick in bricks)

    def reset(self) -> None:
        """
        Reset the score and lives to their initial values.
        """
        self._score = 0
        self._lives = 3