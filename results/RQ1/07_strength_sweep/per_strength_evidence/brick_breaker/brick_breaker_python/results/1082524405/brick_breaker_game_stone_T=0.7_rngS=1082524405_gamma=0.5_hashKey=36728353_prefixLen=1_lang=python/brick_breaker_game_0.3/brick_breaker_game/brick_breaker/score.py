"""
Score tracking and win/loss conditions for the Brick Breaker game.

This module manages the player's score and determines game end conditions
based on brick destruction and ball loss.
"""

from typing import List


class Score:
    """
    Manages the game score and win/loss conditions.
    
    Tracks points earned from destroying bricks and determines when the game
    should end based on win or loss conditions.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score (int): Starting score, defaults to 0
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        
    @property
    def value(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score
        """
        return self._score
        
    @property
    def bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.
        
        Returns:
            int: Number of bricks destroyed
        """
        return self._bricks_destroyed
        
    def update(self, bricks: List['Brick']) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks (List[Brick]): List of all bricks in the game
        """
        # Count destroyed bricks and update score
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        if destroyed_count > self._bricks_destroyed:
            # Award points for each newly destroyed brick
            points_earned = (destroyed_count - self._bricks_destroyed) * 10
            self._score += points_earned
            self._bricks_destroyed = destroyed_count
            
    def is_win(self, bricks: List['Brick']) -> bool:
        """
        Check if the player has won the game.
        
        A win occurs when all bricks have been destroyed.
        
        Args:
            bricks (List[Brick]): List of all bricks in the game
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return all(brick.destroyed for brick in bricks)
        
    def is_loss(self, lives: int) -> bool:
        """
        Check if the player has lost the game.
        
        A loss occurs when the player runs out of lives.
        
        Args:
            lives (int): Current number of remaining lives
            
        Returns:
            bool: True if no lives remain, False otherwise
        """
        return lives <= 0