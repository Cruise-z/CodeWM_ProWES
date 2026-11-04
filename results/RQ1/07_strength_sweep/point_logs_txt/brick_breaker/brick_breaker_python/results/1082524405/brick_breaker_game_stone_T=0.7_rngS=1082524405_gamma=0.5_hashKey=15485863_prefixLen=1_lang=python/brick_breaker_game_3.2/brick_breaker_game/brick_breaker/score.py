"""
Score management for the brick breaker game.

This module defines the Score class which handles the scoring system,
lives tracking, and win/loss conditions.
"""

from typing import Optional


class Score:
    """
    Represents the score and lives in the brick breaker game.
    
    Manages points earned by destroying bricks and tracks remaining lives.
    """

    def __init__(self, initial_points: int = 0, initial_lives: int = 3) -> None:
        """
        Initialize the score with starting points and lives.
        
        Args:
            initial_points: Starting point count (default: 0)
            initial_lives: Starting life count (default: 3)
        """
        self.points = initial_points
        self.lives = initial_lives

    def update(self, points: int = 10) -> None:
        """
        Update the score by adding points.
        
        Args:
            points: Points to add to the score (default: 10)
        """
        self.points += points

    def lose_life(self) -> None:
        """
        Decrease the number of lives by one.
        
        This is typically called when the ball falls below the paddle.
        """
        self.lives -= 1

    def is_game_over(self) -> bool:
        """
        Check if the game is over due to lack of lives.
        
        Returns:
            True if lives are zero or less, False otherwise
        """
        return self.lives <= 0

    def has_won(self, total_bricks: int) -> bool:
        """
        Check if the player has won by destroying all bricks.
        
        Args:
            total_bricks: Total number of bricks in the game
            
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        # Note: This would need to be tracked elsewhere in a real implementation
        # For now, we assume this is handled by the game logic
        return False

    def reset(self) -> None:
        """
        Reset the score and lives to their initial values.
        """
        self.points = 0
        self.lives = 3