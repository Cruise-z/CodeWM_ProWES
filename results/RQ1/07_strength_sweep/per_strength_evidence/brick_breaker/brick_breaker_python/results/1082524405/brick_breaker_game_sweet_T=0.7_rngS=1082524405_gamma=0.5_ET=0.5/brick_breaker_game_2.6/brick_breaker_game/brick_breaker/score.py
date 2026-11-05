"""
Score tracking and game end conditions for the Brick Breaker game.

This module contains the Score class which manages the player's score
and determines win/lose conditions based on game progress.
"""

from typing import List
from .brick import Brick


class Score:
    """Tracks the player's score and game end conditions."""

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize the score tracker.

        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score

    @property
    def value(self) -> int:
        """
        Get the current score value.
        
        Returns:
            The current score
        """
        return self._score

    def update(self, bricks: List[Brick]) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks: List of all bricks in the game
        """
        # Count destroyed bricks and update score
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        self._score = destroyed_count * 10  # 10 points per brick

    def is_win(self, bricks: List[Brick]) -> bool:
        """
        Check if the player has won the game.
        
        Args:
            bricks: List of all bricks in the game
            
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return all(brick.destroyed for brick in bricks)

    def is_loss(self, ball_y: float, screen_height: int) -> bool:
        """
        Check if the player has lost the game.
        
        Args:
            ball_y: Current y-coordinate of the ball
            screen_height: Height of the game screen
            
        Returns:
            True if the ball has fallen below the screen, False otherwise
        """
        return ball_y >= screen_height