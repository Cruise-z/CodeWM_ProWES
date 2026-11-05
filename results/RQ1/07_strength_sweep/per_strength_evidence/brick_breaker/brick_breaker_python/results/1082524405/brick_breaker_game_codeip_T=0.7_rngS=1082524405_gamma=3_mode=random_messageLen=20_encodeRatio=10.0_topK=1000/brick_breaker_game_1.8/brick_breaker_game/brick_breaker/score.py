"""
Score tracking and game end conditions for the Brick Breaker game.

This module handles the scoring system and determines when the game is won or lost.
"""

from typing import List
from .brick import Brick


class Score:
    """
    Tracks the player's score and game state in the Brick Breaker game.
    
    The score increases when bricks are destroyed, and the game ends when
    all bricks are cleared or the ball goes off the screen.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize the Score tracker.
        
        Args:
            initial_score (int): Starting score value (default: 0).
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        
    def update(self, bricks: List[Brick]) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks (List[Brick]): List of all bricks in the game.
        """
        # Count destroyed bricks and update score
        destroyed_count = sum(1 for brick in bricks if brick.is_destroyed())
        if destroyed_count > self._bricks_destroyed:
            # Award points for each new destroyed brick
            points_earned = (destroyed_count - self._bricks_destroyed) * 10
            self._score += points_earned
            self._bricks_destroyed = destroyed_count
            
    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score.
        """
        return self._score
        
    def is_game_won(self, bricks: List[Brick]) -> bool:
        """
        Check if the game has been won (all bricks destroyed).
        
        Args:
            bricks (List[Brick]): List of all bricks in the game.
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise.
        """
        return all(brick.is_destroyed() for brick in bricks)
        
    def is_game_lost(self, bricks: List[Brick], ball_y_position: float, 
                     screen_height: int) -> bool:
        """
        Check if the game has been lost (ball went off screen).
        
        Args:
            bricks (List[Brick]): List of all bricks in the game.
            ball_y_position (float): Current y-position of the ball.
            screen_height (int): Height of the game screen.
            
        Returns:
            bool: True if the ball is below the screen, False otherwise.
        """
        return ball_y_position > screen_height