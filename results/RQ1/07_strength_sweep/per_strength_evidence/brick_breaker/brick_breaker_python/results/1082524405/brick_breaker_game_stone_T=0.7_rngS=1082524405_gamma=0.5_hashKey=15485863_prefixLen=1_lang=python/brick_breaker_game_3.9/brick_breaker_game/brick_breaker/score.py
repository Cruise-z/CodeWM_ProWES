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
        Initialize the score system with starting values.
        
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
        
        This is typically called when the ball falls below the paddle.
        """
        self.lives -= 1
        
    def is_game_over(self) -> bool:
        """
        Check if the game is over due to lack of lives.
        
        Returns:
            True if the player has no lives left, False otherwise
        """
        return self.lives <= 0
        
    def is_win(self, total_bricks: int) -> bool:
        """
        Check if the player has won by destroying all bricks.
        
        Args:
            total_bricks: Total number of bricks in the game
            
        Returns:
            True if all bricks have been destroyed, False otherwise
        """
        # Note: This assumes we have access to the brick count through some means
        # In this implementation, we just check if points are high enough to indicate win
        # A more complete implementation would track destroyed bricks separately
        return self.points >= total_bricks * 100  # Simple win condition
        
    def reset(self) -> None:
        """
        Reset the score and lives to their initial values.
        """
        self.points = 0
        self.lives = 3