"""
Score and win/loss rules for the Brick Breaker game.

This module defines the Score class which handles scoring logic,
win conditions, and loss conditions for the game.
"""

from typing import List


class Score:
    """
    Represents the score tracking system for the Brick Breaker game.
    
    This class manages the player's score, checks for win/loss conditions,
    and provides methods to update the score based on game events.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score (int): The starting score, defaults to 0
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        self._max_bricks = 0
        
    def update(self, bricks: List['Brick']) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks (List[Brick]): List of all bricks in the game
        """
        # Count destroyed bricks
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        
        # Update score if bricks were destroyed
        if destroyed_count > self._bricks_destroyed:
            # Simple scoring: 10 points per brick destroyed
            points_earned = (destroyed_count - self._bricks_destroyed) * 10
            self._score += points_earned
            self._bricks_destroyed = destroyed_count
            
    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score
        """
        return self._score
        
    def set_max_bricks(self, count: int) -> None:
        """
        Set the maximum number of bricks in the game.
        
        Args:
            count (int): The total number of bricks
        """
        self._max_bricks = count
        
    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= self._max_bricks
        
    def is_loss(self, ball_y: float, screen_height: float) -> bool:
        """
        Check if the player has lost the game.
        
        Args:
            ball_y (float): Current y-coordinate of the ball
            screen_height (float): Height of the game screen
            
        Returns:
            bool: True if the ball has passed the bottom of the screen, False otherwise
        """
        return ball_y > screen_height