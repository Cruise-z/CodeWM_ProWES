"""
Score tracking and win/loss conditions for the brick breaker game.

This module manages the player's score and determines game end conditions
based on brick destruction and ball loss.
"""

from typing import List
from .brick import Brick


class Score:
    """
    Tracks the player's score and game end conditions.
    
    The score increases when bricks are destroyed and decreases when the ball is lost.
    The game ends when all bricks are destroyed (win) or when the ball is lost (lose).
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize the score tracker.
        
        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._lives = 3

    @property
    def value(self) -> int:
        """
        Get the current score.
        
        Returns:
            Current score value
        """
        return self._score

    @property
    def lives(self) -> int:
        """
        Get the number of remaining lives.
        
        Returns:
            Number of lives remaining
        """
        return self._lives

    def update(self, bricks: List[Brick]) -> bool:
        """
        Update the score based on destroyed bricks and check game end conditions.
        
        Args:
            bricks: List of all bricks in the game
            
        Returns:
            True if all bricks are destroyed (win condition), False otherwise
        """
        # Count destroyed bricks
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        
        # Update score (10 points per brick)
        self._score = destroyed_count * 10
        
        # Check if all bricks are destroyed
        if destroyed_count == len(bricks):
            return True  # Win condition
        
        return False  # Game continues

    def lose_life(self) -> bool:
        """
        Decrement the player's lives.
        
        Returns:
            True if the player has no lives left (lose condition), False otherwise
        """
        self._lives -= 1
        return self._lives <= 0  # Lose condition