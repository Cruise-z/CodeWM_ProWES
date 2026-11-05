"""
Score tracking and game end conditions for the Brick Breaker game.

This module handles the scoring system and determines win/loss conditions
based on the number of bricks destroyed and lives remaining.
"""

from typing import List, Tuple


class Score:
    """
    Tracks the player's score and game state in the Brick Breaker game.
    
    The score is updated when bricks are destroyed, and win/loss conditions
    are checked based on the remaining bricks and lives.
    """

    def __init__(self, initial_score: int = 0, lives: int = 3):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score: Starting score (default: 0)
            lives: Number of lives the player has (default: 3)
        """
        self._score = initial_score
        self._lives = lives

    @property
    def score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score
        """
        return self._score

    @property
    def lives(self) -> int:
        """
        Get the remaining lives.
        
        Returns:
            int: The number of remaining lives
        """
        return self._lives

    def update(self, bricks: List[Tuple[float, float, float, float]], 
               destroyed_bricks: List[bool]) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks: List of brick rectangles as (x, y, width, height)
            destroyed_bricks: List of boolean values indicating if each brick is destroyed
        """
        for i, is_destroyed in enumerate(destroyed_bricks):
            if is_destroyed and i < len(bricks):
                # Each brick gives 10 points
                self._score += 10

    def lose_life(self) -> None:
        """
        Decrease the player's lives by one.
        """
        self._lives -= 1

    def is_game_over(self, bricks: List[Tuple[float, float, float, float]]) -> bool:
        """
        Check if the game is over (no lives left).
        
        Args:
            bricks: List of brick rectangles as (x, y, width, height)
            
        Returns:
            bool: True if the game is over, False otherwise
        """
        return self._lives <= 0

    def is_win(self, bricks: List[Tuple[float, float, float, float]], 
               destroyed_bricks: List[bool]) -> bool:
        """
        Check if the player has won (all bricks destroyed).
        
        Args:
            bricks: List of brick rectangles as (x, y, width, height)
            destroyed_bricks: List of boolean values indicating if each brick is destroyed
            
        Returns:
            bool: True if the player has won, False otherwise
        """
        if not bricks:
            return True
            
        # Check if all bricks are destroyed
        return all(destroyed_bricks)