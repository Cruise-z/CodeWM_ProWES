"""
Score tracking and win/loss conditions for the brick breaker game.

This module defines the Score class which manages the player's score
and determines game end conditions.
"""

from typing import Optional


class Score:
    """
    Represents the score in the brick breaker game.
    
    Tracks the player's points and determines when the game is won or lost.
    """
    
    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize a new score tracker.
        
        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._max_bricks = 0
        self._bricks_destroyed = 0
    
    def update(self, points: int = 10) -> None:
        """
        Update the score by adding points.
        
        Args:
            points: Points to add to the current score (default: 10)
        """
        self._score += points
    
    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            The current score value
        """
        return self._score
    
    def set_max_bricks(self, count: int) -> None:
        """
        Set the maximum number of bricks in the game.
        
        Args:
            count: Total number of bricks in the level
        """
        self._max_bricks = count
        self._bricks_destroyed = 0
    
    def increment_destroyed_bricks(self) -> None:
        """
        Increment the count of destroyed bricks.
        """
        self._bricks_destroyed += 1
    
    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        Returns:
            True if all bricks have been destroyed, False otherwise
        """
        return self._max_bricks > 0 and self._bricks_destroyed >= self._max_bricks
    
    def is_loss(self, ball_y: float, screen_height: float) -> bool:
        """
        Check if the player has lost the game.
        
        Args:
            ball_y: Current y-coordinate of the ball
            screen_height: Height of the game screen
            
        Returns:
            True if the ball has fallen below the screen, False otherwise
        """
        return ball_y > screen_height
    
    def reset(self) -> None:
        """
        Reset the score to zero and clear brick counters.
        """
        self._score = 0
        self._max_bricks = 0
        self._bricks_destroyed = 0