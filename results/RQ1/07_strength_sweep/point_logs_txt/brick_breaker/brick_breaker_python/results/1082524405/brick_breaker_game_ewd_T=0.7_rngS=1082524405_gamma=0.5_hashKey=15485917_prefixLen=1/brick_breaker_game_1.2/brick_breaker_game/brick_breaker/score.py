"""
Score tracking and game end conditions for the brick breaker game.

This module handles score calculation, win/loss conditions,
and game state management based on scoring.
"""

from typing import Optional


class Score:
    """
    Manages the player's score and game end conditions.
    
    This class tracks the current score and determines when the player wins
    or loses based on the number of bricks destroyed and lives remaining.
    """

    def __init__(self, initial_score: int = 0, lives: int = 3):
        """
        Initialize the score tracker.
        
        Args:
            initial_score: Starting score (default: 0)
            lives: Number of lives the player starts with (default: 3)
        """
        self._score = initial_score
        self._lives = lives
        self._bricks_destroyed = 0
        self._total_bricks = 0

    def update(self, points: int = 10) -> None:
        """
        Update the score by adding points.
        
        Args:
            points: Points to add to the score (default: 10)
        """
        self._score += points

    def lose_life(self) -> None:
        """
        Decrease the player's lives by one.
        """
        self._lives -= 1

    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score
        """
        return self._score

    def get_lives(self) -> int:
        """
        Get the number of lives remaining.
        
        Returns:
            int: The number of lives remaining
        """
        return self._lives

    def increment_bricks_destroyed(self) -> None:
        """
        Increment the count of destroyed bricks.
        """
        self._bricks_destroyed += 1

    def set_total_bricks(self, total: int) -> None:
        """
        Set the total number of bricks in the game.
        
        Args:
            total: Total number of bricks
        """
        self._total_bricks = total

    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= self._total_bricks

    def is_game_over(self) -> bool:
        """
        Check if the game is over (player has no lives).
        
        Returns:
            bool: True if player has no lives left, False otherwise
        """
        return self._lives <= 0

    def reset(self, initial_score: int = 0, lives: int = 3) -> None:
        """
        Reset the score and game state.
        
        Args:
            initial_score: Starting score (default: 0)
            lives: Number of lives to reset to (default: 3)
        """
        self._score = initial_score
        self._lives = lives
        self._bricks_destroyed = 0
        self._total_bricks = 0