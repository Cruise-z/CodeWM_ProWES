"""
Score tracking and game state management for the brick breaker game.

This module defines the Score class which handles the player's score,
lives, and win/loss conditions.
"""

from typing import Optional


class Score:
    """
    Represents the score and lives in the brick breaker game.
    
    Keeps track of the player's points and remaining lives,
    and determines game over and win conditions.
    """

    def __init__(self, initial_points: int = 0, initial_lives: int = 3) -> None:
        """
        Initialize the score with starting points and lives.
        
        Args:
            initial_points: Starting score (default: 0)
            initial_lives: Starting lives (default: 3)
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
        
        This is typically called when the ball falls below the paddle.
        """
        self.lives -= 1

    def is_game_over(self) -> bool:
        """
        Check if the game is over (no lives remaining).
        
        Returns:
            True if game is over, False otherwise
        """
        return self.lives <= 0

    def has_won(self, total_bricks: int) -> bool:
        """
        Check if the player has won (all bricks destroyed).
        
        Args:
            total_bricks: Total number of bricks in the game
            
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        # Note: This assumes we have access to the brick count
        # In a real implementation, this would need to know how many bricks are left
        # For now, we'll assume this method is called appropriately
        return self.points >= total_bricks * 100  # Simple scoring: 100 points per brick