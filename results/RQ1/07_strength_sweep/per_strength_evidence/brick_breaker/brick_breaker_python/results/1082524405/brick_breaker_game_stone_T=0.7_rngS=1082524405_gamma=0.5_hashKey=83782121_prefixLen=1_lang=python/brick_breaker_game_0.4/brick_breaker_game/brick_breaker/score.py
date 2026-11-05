"""
Score tracking and game end conditions for the Brick Breaker game.

This module handles the scoring system and determines when the game
should end based on win/lose conditions.
"""

from typing import List


class Score:
    """
    Manages the player's score and game end conditions.
    
    This class tracks the current score and determines if the player
    has won or lost the game based on the number of destroyed bricks
    and remaining lives.
    """

    def __init__(self, initial_score: int = 0, lives: int = 3):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score: Starting score value (default: 0)
            lives: Number of lives the player has (default: 3)
        """
        self.score = initial_score
        self.lives = lives
        self.bricks_destroyed = 0
        self.total_bricks = 0

    def update(self, bricks: List['Brick']) -> None:
        """
        Update the score based on destroyed bricks and check game end conditions.
        
        Args:
            bricks: List of all bricks in the game
        """
        # Count destroyed bricks
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        
        # Update score if new bricks were destroyed
        if destroyed_count > self.bricks_destroyed:
            # Simple scoring: 10 points per brick
            self.score += (destroyed_count - self.bricks_destroyed) * 10
            self.bricks_destroyed = destroyed_count
            
        # Update total bricks count (only once)
        if self.total_bricks == 0:
            self.total_bricks = len(bricks)

    def lose_life(self) -> None:
        """
        Decrease the player's remaining lives by one.
        
        This is typically called when the ball falls below the paddle.
        """
        self.lives -= 1

    def is_game_over(self) -> bool:
        """
        Check if the game is over due to losing all lives.
        
        Returns:
            bool: True if game is over (no lives left), False otherwise
        """
        return self.lives <= 0

    def is_win(self) -> bool:
        """
        Check if the player has won by destroying all bricks.
        
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return self.total_bricks > 0 and self.bricks_destroyed >= self.total_bricks