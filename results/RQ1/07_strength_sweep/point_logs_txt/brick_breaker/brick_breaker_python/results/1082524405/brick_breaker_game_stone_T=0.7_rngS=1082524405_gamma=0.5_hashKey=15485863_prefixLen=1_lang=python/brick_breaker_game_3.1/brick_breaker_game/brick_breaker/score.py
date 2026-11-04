"""
Score tracking and game state management for the brick breaker game.

This module handles the scoring system, lives tracking, and win/loss conditions
for the brick breaker game.
"""

from typing import Optional


class Score:
    """
    Manages the score and lives in the brick breaker game.
    
    Keeps track of the player's points and remaining lives,
    and determines game over and win conditions.
    """

    def __init__(self, initial_points: int = 0, initial_lives: int = 3) -> None:
        """
        Initialize the score manager.
        
        Args:
            initial_points: Starting points (default: 0)
            initial_lives: Starting lives (default: 3)
        """
        self.points = initial_points
        self.lives = initial_lives

    def update(self, points: int = 0, decrease_life: bool = False) -> None:
        """
        Update the score and lives.
        
        Args:
            points: Points to add to the score (default: 0)
            decrease_life: If True, decrease lives by 1 (default: False)
        """
        self.points += points
        
        if decrease_life:
            self.lives -= 1

    def is_game_over(self) -> bool:
        """
        Check if the game is over (no lives left).
        
        Returns:
            True if game is over, False otherwise
        """
        return self.lives <= 0

    def is_win(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """
        Check if the player has won (all bricks destroyed).
        
        Args:
            bricks_destroyed: Number of bricks destroyed
            total_bricks: Total number of bricks in the level
            
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return bricks_destroyed >= total_bricks

    def reset(self, initial_points: int = 0, initial_lives: int = 3) -> None:
        """
        Reset the score and lives to initial values.
        
        Args:
            initial_points: Starting points (default: 0)
            initial_lives: Starting lives (default: 3)
        """
        self.points = initial_points
        self.lives = initial_lives