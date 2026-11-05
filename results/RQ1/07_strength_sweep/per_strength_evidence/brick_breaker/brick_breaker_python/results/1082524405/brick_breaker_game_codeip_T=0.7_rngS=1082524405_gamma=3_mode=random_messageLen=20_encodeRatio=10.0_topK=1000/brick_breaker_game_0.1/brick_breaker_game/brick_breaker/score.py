"""
Score and win/loss rules for the Brick Breaker game.

This module provides the Score class which handles scoring logic,
determining win/loss conditions, and managing the game's score state.
"""

from typing import List


class Score:
    """
    Manages the scoring system and game end conditions for the Brick Breaker game.
    
    The Score class tracks the player's points and determines when the game
    should end based on whether all bricks have been destroyed or the ball
    has been missed.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score (int): Starting score, defaults to 0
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
        # Count destroyed bricks and update score
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        if destroyed_count > self._bricks_destroyed:
            # Award points for each newly destroyed brick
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
        Set the total number of bricks in the game.
        
        Args:
            count (int): Total number of bricks
        """
        self._max_bricks = count
        
    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        Returns:
            bool: True if all bricks have been destroyed, False otherwise
        """
        return self._bricks_destroyed >= self._max_bricks
        
    def is_loss(self, ball_y: float, screen_height: float) -> bool:
        """
        Check if the player has lost the game.
        
        Args:
            ball_y (float): Current y-coordinate of the ball
            screen_height (float): Height of the game screen
            
        Returns:
            bool: True if the ball has passed the paddle, False otherwise
        """
        return ball_y > screen_height