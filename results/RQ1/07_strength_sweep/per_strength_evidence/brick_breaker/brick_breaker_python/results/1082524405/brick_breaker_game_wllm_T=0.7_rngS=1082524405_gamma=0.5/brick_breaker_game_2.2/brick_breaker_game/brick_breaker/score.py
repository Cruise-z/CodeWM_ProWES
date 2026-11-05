"""
Score tracking and game end conditions for the Brick Breaker game.

This module handles the scoring system and determines when the game is won or lost.
"""

from typing import List


class Score:
    """
    Tracks the player's score and game state in the Brick Breaker game.
    
    The score increases when bricks are destroyed and decreases when the ball
    passes below the paddle. The game ends when all bricks are destroyed or
    the ball is missed.
    """

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize the score tracker.
        
        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        self._max_bricks = 0

    def update(self, bricks: List['Brick']) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks: List of brick objects to check for destruction
        """
        # Count destroyed bricks and update score
        destroyed_count = sum(1 for brick in bricks if brick.is_destroyed())
        if destroyed_count > self._bricks_destroyed:
            # Award points for each destroyed brick
            points_earned = (destroyed_count - self._bricks_destroyed) * 10
            self._score += points_earned
            self._bricks_destroyed = destroyed_count

    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            The current score value
        """
        return self._score

    def set_max_bricks(self, count: int) -> None:
        """
        Set the total number of bricks in the game.
        
        Args:
            count: Total number of bricks
        """
        self._max_bricks = count

    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= self._max_bricks

    def is_loss(self, ball_y: float, screen_height: float) -> bool:
        """
        Check if the player has lost the game.
        
        The player loses when the ball passes below the paddle.
        
        Args:
            ball_y: Current y-coordinate of the ball
            screen_height: Height of the game screen
            
        Returns:
            True if the ball has passed below the paddle, False otherwise
        """
        return ball_y > screen_height