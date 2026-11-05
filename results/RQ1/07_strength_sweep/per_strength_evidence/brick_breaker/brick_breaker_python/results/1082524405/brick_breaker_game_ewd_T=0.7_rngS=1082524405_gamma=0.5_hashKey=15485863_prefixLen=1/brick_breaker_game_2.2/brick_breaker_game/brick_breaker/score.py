"""
Score tracking and win/loss conditions for the brick breaker game.

This module manages the player's score and determines game win/loss states.
"""

from typing import List


class Score:
    """
    Tracks the player's score and game state in the brick breaker game.
    
    This class handles score updates, win conditions (all bricks destroyed),
    and loss conditions (ball falls below paddle).
    """
    
    def __init__(self, initial_score: int = 0):
        """
        Initialize the score tracker.
        
        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        self._max_bricks = 0
        
    def update(self, points: int = 10) -> None:
        """
        Update the player's score.
        
        Args:
            points: Points to add to the score (default: 10)
        """
        self._score += points
        
    def increment_bricks_destroyed(self) -> None:
        """
        Increment the count of destroyed bricks.
        
        This should be called whenever a brick is successfully destroyed.
        """
        self._bricks_destroyed += 1
        
    def set_total_bricks(self, count: int) -> None:
        """
        Set the total number of bricks in the game.
        
        Args:
            count: Total number of bricks in the level
        """
        self._max_bricks = count
        
    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            Current score value
        """
        return self._score
        
    def get_bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.
        
        Returns:
            Number of destroyed bricks
        """
        return self._bricks_destroyed
        
    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= self._max_bricks
        
    def is_loss(self, ball_y: float, screen_height: int) -> bool:
        """
        Check if the player has lost the game.
        
        Args:
            ball_y: Current y-coordinate of the ball
            screen_height: Height of the game screen
            
        Returns:
            True if the ball has fallen below the paddle, False otherwise
        """
        return ball_y > screen_height
        
    def reset(self) -> None:
        """
        Reset the score and brick counts to initial values.
        """
        self._score = 0
        self._bricks_destroyed = 0
        self._max_bricks = 0