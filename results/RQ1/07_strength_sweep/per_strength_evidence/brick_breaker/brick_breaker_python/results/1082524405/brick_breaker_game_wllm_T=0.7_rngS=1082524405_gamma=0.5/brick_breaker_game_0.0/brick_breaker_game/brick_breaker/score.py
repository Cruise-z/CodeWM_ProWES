"""
Score tracking and game end conditions for the Brick Breaker game.

This module provides the Score class which handles scoring logic,
win/loss conditions, and game state management based on score.
"""

from typing import List


class Score:
    """
    Manages the game score and determines win/lose conditions.
    
    The Score class tracks points earned by destroying bricks and
    checks if the player has won or lost the game based on score thresholds.
    """

    def __init__(self, initial_score: int = 0, win_threshold: int = 1000, lose_threshold: int = -100):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score (int): Starting score, defaults to 0
            win_threshold (int): Score needed to win, defaults to 1000
            lose_threshold (int): Score at which player loses, defaults to -100
        """
        self._score = initial_score
        self._win_threshold = win_threshold
        self._lose_threshold = lose_threshold
        self._bricks_destroyed = 0
        
    def update(self, bricks: List['Brick']) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks (List[Brick]): List of all bricks in the game
        """
        # Count destroyed bricks
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        
        # Only update if number of destroyed bricks changed
        if destroyed_count > self._bricks_destroyed:
            # Each brick gives 10 points
            points_earned = (destroyed_count - self._bricks_destroyed) * 10
            self._score += points_earned
            self._bricks_destroyed = destroyed_count
            
    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: Current score
        """
        return self._score
        
    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        Returns:
            bool: True if score meets or exceeds win threshold, False otherwise
        """
        return self._score >= self._win_threshold
        
    def is_lose(self) -> bool:
        """
        Check if the player has lost the game.
        
        Returns:
            bool: True if score falls below lose threshold, False otherwise
        """
        return self._score <= self._lose_threshold
        
    def reset(self) -> None:
        """
        Reset the score to initial value.
        """
        self._score = 0
        self._bricks_destroyed = 0