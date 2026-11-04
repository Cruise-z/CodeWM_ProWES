"""
Score tracking and win/loss conditions for the Brick Breaker game.

This module manages the player's score and determines game end conditions
based on brick destruction and ball loss.
"""

from typing import List


class Score:
    """
    Manages the score and game end conditions for the Brick Breaker game.
    
    Tracks points earned by destroying bricks and determines when the game
    is won (all bricks destroyed) or lost (ball lost).
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize a new Score instance.
        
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
            bricks: List of all bricks in the game
        """
        # Count destroyed bricks
        destroyed_count = sum(1 for brick in bricks if brick.is_destroyed())
        
        # Update score if new bricks were destroyed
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

    def is_game_won(self) -> bool:
        """
        Check if the game has been won.
        
        Returns:
            True if all bricks have been destroyed, False otherwise
        """
        return self._bricks_destroyed >= self._max_bricks

    def is_game_lost(self, ball_lost: bool) -> bool:
        """
        Check if the game has been lost.
        
        Args:
            ball_lost: Whether the ball has been lost
            
        Returns:
            True if the ball was lost, False otherwise
        """
        return ball_lost