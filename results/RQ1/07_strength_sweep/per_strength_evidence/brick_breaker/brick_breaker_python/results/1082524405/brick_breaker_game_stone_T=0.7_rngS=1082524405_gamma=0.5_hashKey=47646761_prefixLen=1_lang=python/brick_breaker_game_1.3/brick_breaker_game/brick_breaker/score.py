"""
Score tracking and game end conditions for the Brick Breaker game.

This module defines the Score class which handles scoring logic,
win/loss conditions, and game state management.
"""

from typing import Tuple


class Score:
    """
    Represents the score tracking system for the Brick Breaker game.
    
    This class manages the player's score, checks for win/loss conditions,
    and determines when the game should end.
    """

    def __init__(self, initial_points: int = 0):
        """
        Initialize a new Score instance.
        
        Args:
            initial_points: Initial score points (default: 0)
        """
        self.points: int = initial_points
        self.lives: int = 3  # Player starts with 3 lives
        self.game_over: bool = False
        self.win: bool = False

    def update(self, points: int) -> None:
        """
        Update the player's score.
        
        Args:
            points: Points to add to the current score
        """
        self.points += points

    def lose_life(self) -> None:
        """
        Decrease player's remaining lives by one.
        
        If lives reach zero, game over is triggered.
        """
        self.lives -= 1
        if self.lives <= 0:
            self.game_over = True

    def check_win_condition(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """
        Check if the player has won the game.
        
        Args:
            bricks_destroyed: Number of bricks already destroyed
            total_bricks: Total number of bricks in the level
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        if bricks_destroyed >= total_bricks:
            self.win = True
            return True
        return False

    def reset(self) -> None:
        """
        Reset the score and game state to initial values.
        """
        self.points = 0
        self.lives = 3
        self.game_over = False
        self.win = False