"""
Score tracking and game end conditions for the Brick Breaker game.

This module defines the Score class which handles scoring logic,
win/loss conditions, and game state management based on score.
"""

from typing import Optional


class Score:
    """
    Tracks the player's score and determines game end conditions.
    
    The score increases when bricks are destroyed. The game ends when
    all bricks are cleared (win condition) or when the ball falls below
    the paddle (lose condition).
    """

    def __init__(self, initial_value: int = 0) -> None:
        """
        Initialize a new Score instance.
        
        Args:
            initial_value: Starting score value (default: 0)
        """
        self._value = initial_value
        self._max_score = 0  # Will be set when bricks are initialized
        
    @property
    def value(self) -> int:
        """
        Get the current score.
        
        Returns:
            The current score value
        """
        return self._value
        
    @property
    def max_score(self) -> int:
        """
        Get the maximum possible score.
        
        Returns:
            The maximum score achievable in the current game
        """
        return self._max_score
        
    def update(self, points: int) -> None:
        """
        Update the score by adding points.
        
        Args:
            points: Number of points to add to the score
        """
        self._value += points
        
    def set_max_score(self, max_score: int) -> None:
        """
        Set the maximum possible score for this game.
        
        Args:
            max_score: Maximum score achievable in current game setup
        """
        self._max_score = max_score
        
    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        Returns:
            True if all bricks have been destroyed, False otherwise
        """
        return self._value >= self._max_score
        
    def is_loss(self, bricks_remaining: int) -> bool:
        """
        Check if the player has lost the game.
        
        Args:
            bricks_remaining: Number of bricks still active
            
        Returns:
            True if no bricks remain (game over), False otherwise
        """
        return bricks_remaining <= 0