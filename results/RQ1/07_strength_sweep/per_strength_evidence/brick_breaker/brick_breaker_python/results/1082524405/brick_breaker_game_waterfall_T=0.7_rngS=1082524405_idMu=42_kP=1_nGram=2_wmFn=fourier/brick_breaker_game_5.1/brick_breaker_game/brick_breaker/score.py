"""
Score tracking and win/loss conditions for the brick breaker game.

This module handles the scoring system and determines game end conditions
based on brick destruction and ball loss.
"""

from typing import List


class Score:
    """
    Tracks the player's score and game end conditions.
    
    This class manages the current score, tracks destroyed bricks,
    and determines when the player wins or loses the game.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize the score tracker.
        
        Args:
            initial_score: Starting score for the game
        """
        self.current_score = initial_score
        self.bricks_destroyed = 0
        self.max_bricks = 0

    def update(self, bricks: List['Brick']) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks: List of all bricks in the game
        """
        # Count destroyed bricks
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        
        # Only update if there's a change
        if destroyed_count > self.bricks_destroyed:
            # Calculate points based on number of bricks destroyed
            points_earned = (destroyed_count - self.bricks_destroyed) * 10
            self.current_score += points_earned
            self.bricks_destroyed = destroyed_count

    def set_total_bricks(self, count: int) -> None:
        """
        Set the total number of bricks in the game.
        
        Args:
            count: Total number of bricks
        """
        self.max_bricks = count

    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        Returns:
            True if all bricks have been destroyed, False otherwise
        """
        return self.bricks_destroyed >= self.max_bricks

    def is_loss(self, balls_lost: int, max_lives: int) -> bool:
        """
        Check if the player has lost the game.
        
        Args:
            balls_lost: Number of balls that have been lost
            max_lives: Maximum number of lives the player has
            
        Returns:
            True if player has lost all lives, False otherwise
        """
        return balls_lost >= max_lives