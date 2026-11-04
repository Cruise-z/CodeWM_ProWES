"""
Score tracking and game end conditions for the brick breaker game.

This module manages the player's score and determines win/loss conditions
based on brick destruction and ball loss.
"""

from typing import List
from .brick import Brick


class Score:
    """
    Manages the game score and win/loss conditions.
    
    Tracks points earned from destroying bricks and determines if the player has won
    or lost the game.
    """
    
    def __init__(self, initial_score: int = 0):
        """
        Initialize the score manager.
        
        Args:
            initial_score (int): Starting score value (default: 0)
        """
        self._score = initial_score
        
    def update(self, bricks: List[Brick]) -> None:
        """
        Update the score based on destroyed bricks.
        
        Each destroyed brick contributes to the player's score.
        
        Args:
            bricks (List[Brick]): List of all bricks in the game
        """
        # Count destroyed bricks and update score
        destroyed_count = sum(1 for brick in bricks if brick.is_destroyed())
        self._score = destroyed_count * 10  # 10 points per brick
        
    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score
        """
        return self._score
        
    def is_win(self, bricks: List[Brick]) -> bool:
        """
        Check if the player has won the game.
        
        Win condition: All bricks have been destroyed.
        
        Args:
            bricks (List[Brick]): List of all bricks in the game
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return all(brick.is_destroyed() for brick in bricks)
        
    def is_loss(self, ball_y: float, screen_height: int) -> bool:
        """
        Check if the player has lost the game.
        
        Loss condition: Ball has fallen below the screen.
        
        Args:
            ball_y (float): Current y-coordinate of the ball
            screen_height (int): Height of the game screen
            
        Returns:
            bool: True if ball has fallen below screen, False otherwise
        """
        return ball_y > screen_height