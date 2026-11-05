"""
Score tracking and win/loss conditions for the brick breaker game.

This module defines the Score class which handles scoring logic,
checking win/loss conditions, and managing the score state.
"""

from typing import List
from .brick import Brick


class Score:
    """
    Represents the score in the brick breaker game.
    
    This class tracks the player's score and determines win/loss conditions
    based on the number of destroyed bricks.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize the score with an optional starting value.
        
        Args:
            initial_score (int): The initial score value (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0

    @property
    def value(self) -> int:
        """
        Get the current score value.
        
        Returns:
            int: The current score
        """
        return self._score

    @property
    def bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.
        
        Returns:
            int: Number of destroyed bricks
        """
        return self._bricks_destroyed

    def update(self, bricks: List[Brick]) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks (List[Brick]): List of all bricks in the game
        """
        # Count destroyed bricks and update score
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        
        # Only update if there's a change
        if destroyed_count != self._bricks_destroyed:
            self._bricks_destroyed = destroyed_count
            # Award points for each destroyed brick (10 points per brick)
            self._score = self._bricks_destroyed * 10

    def check_win(self, bricks: List[Brick]) -> bool:
        """
        Check if all bricks have been destroyed (win condition).
        
        Args:
            bricks (List[Brick]): List of all bricks in the game
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return len(bricks) > 0 and all(brick.destroyed for brick in bricks)

    def check_loss(self, ball_y: float, screen_height: float) -> bool:
        """
        Check if the ball has fallen below the screen (loss condition).
        
        Args:
            ball_y (float): Current y-coordinate of the ball
            screen_height (float): Height of the game screen
            
        Returns:
            bool: True if ball has fallen below screen, False otherwise
        """
        return ball_y > screen_height