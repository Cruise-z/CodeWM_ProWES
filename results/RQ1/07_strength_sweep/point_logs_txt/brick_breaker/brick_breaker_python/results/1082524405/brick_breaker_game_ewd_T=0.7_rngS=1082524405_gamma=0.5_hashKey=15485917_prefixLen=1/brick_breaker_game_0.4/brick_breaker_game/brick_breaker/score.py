"""
Score tracking and game end conditions for the Brick Breaker game.

This module manages the player's score and determines win/loss conditions
based on the number of bricks destroyed.
"""

from typing import List


class Score:
    """
    Manages the game score and win/loss conditions.
    
    Tracks the player's score and determines when the game should end
    based on whether all bricks have been destroyed or lives are exhausted.
    """

    def __init__(self, initial_score: int = 0, lives: int = 3):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score (int): Starting score, defaults to 0
            lives (int): Number of lives the player has, defaults to 3
        """
        self._score = initial_score
        self._lives = lives
        self._bricks_destroyed = 0
        self._total_bricks = 0
        
    def update(self, bricks: List['Brick']) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks (List[Brick]): List of all bricks in the game
        """
        # Count destroyed bricks
        destroyed_count = sum(1 for brick in bricks if brick.is_destroyed())
        
        # Update if there's a change in destroyed bricks
        if destroyed_count > self._bricks_destroyed:
            # Calculate points based on how many bricks were just destroyed
            points_earned = (destroyed_count - self._bricks_destroyed) * 10
            self._score += points_earned
            self._bricks_destroyed = destroyed_count
            
    def lose_life(self) -> None:
        """
        Decrease the player's remaining lives by one.
        """
        self._lives -= 1
        
    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score
        """
        return self._score
        
    def get_lives(self) -> int:
        """
        Get the number of remaining lives.
        
        Returns:
            int: Number of lives remaining
        """
        return self._lives
        
    def get_bricks_destroyed(self) -> int:
        """
        Get the number of bricks that have been destroyed.
        
        Returns:
            int: Number of destroyed bricks
        """
        return self._bricks_destroyed
        
    def set_total_bricks(self, count: int) -> None:
        """
        Set the total number of bricks in the game.
        
        Args:
            count (int): Total number of bricks
        """
        self._total_bricks = count
        
    def is_game_over(self) -> bool:
        """
        Check if the game is over (no lives left).
        
        Returns:
            bool: True if game is over, False otherwise
        """
        return self._lives <= 0
        
    def is_win(self) -> bool:
        """
        Check if the player has won (all bricks destroyed).
        
        Returns:
            bool: True if player has won, False otherwise
        """
        return self._bricks_destroyed >= self._total_bricks