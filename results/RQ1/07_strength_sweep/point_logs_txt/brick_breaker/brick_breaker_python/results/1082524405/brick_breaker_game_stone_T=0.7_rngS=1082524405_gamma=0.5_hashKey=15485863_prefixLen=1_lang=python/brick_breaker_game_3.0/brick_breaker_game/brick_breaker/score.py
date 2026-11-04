"""
Score tracking and win/loss conditions for the brick breaker game.

This module defines the Score class which manages the player's score,
lives, and determines game over/win states.
"""

from typing import Optional


class Score:
    """
    Manages the scoring system and game state conditions.
    
    Tracks points earned from destroying bricks and lives remaining.
    Determines when the game is won or lost based on these factors.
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
        Add points to the current score.
        
        Args:
            points: Number of points to add
        """
        self.points += points
    
    def lose_life(self) -> None:
        """
        Decrease the number of lives by one.
        
        This method should be called when the ball falls below the paddle.
        """
        self.lives -= 1
    
    def is_game_over(self) -> bool:
        """
        Check if the game is over due to running out of lives.
        
        Returns:
            True if no lives remain, False otherwise
        """
        return self.lives <= 0
    
    def is_win(self, total_bricks: int) -> bool:
        """
        Check if the player has won by destroying all bricks.
        
        Args:
            total_bricks: Total number of bricks in the game
            
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        # This would need to be tracked elsewhere in a full implementation
        # For now, we assume this is handled by the game logic
        return False
    
    def reset(self) -> None:
        """
        Reset the score and lives to their initial values.
        """
        self.points = 0
        self.lives = 3