"""
Score tracking and win/loss conditions for the brick breaker game.

This module manages the player's score and determines game over conditions.
"""

from typing import Optional


class Score:
    """
    Represents the score tracking system for the brick breaker game.
    
    Keeps track of points earned and lives remaining, and determines
    win/loss conditions based on game progress.
    """
    
    def __init__(self, initial_points: int = 0, initial_lives: int = 3) -> None:
        """
        Initialize the score tracking system.
        
        Args:
            initial_points: Starting point count (default: 0)
            initial_lives: Starting life count (default: 3)
        """
        self.points = initial_points
        self.lives = initial_lives
        
    def update(self, points: int) -> None:
        """
        Update the score by adding points.
        
        Args:
            points: Points to add to the current score
        """
        self.points += points
        
    def lose_life(self) -> None:
        """
        Decrease the player's lives by one.
        """
        self.lives -= 1
        
    def has_won(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """
        Check if the player has won the game.
        
        A player wins when all bricks are destroyed.
        
        Args:
            bricks_destroyed: Number of bricks that have been destroyed
            total_bricks: Total number of bricks in the level
            
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return bricks_destroyed >= total_bricks
        
    def has_lost(self) -> bool:
        """
        Check if the player has lost the game.
        
        A player loses when they run out of lives.
        
        Returns:
            True if no lives remain, False otherwise
        """
        return self.lives <= 0
        
    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            Current point count
        """
        return self.points
        
    def get_lives(self) -> int:
        """
        Get the remaining lives.
        
        Returns:
            Current life count
        """
        return self.lives