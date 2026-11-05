"""
Score tracking and game end conditions for the Brick Breaker game.

This module manages the player's score and determines when the game is won or lost.
"""

from typing import Optional


class Score:
    """
    Tracks the player's score and game state in the Brick Breaker game.
    
    This class handles score updates, win/loss conditions, and game state management.
    """

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize a new Score instance.
        
        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._win = False
        self._lose = False

    @property
    def value(self) -> int:
        """
        Get the current score.
        
        Returns:
            Current score value
        """
        return self._score

    @property
    def win(self) -> bool:
        """
        Check if the player has won the game.
        
        Returns:
            True if the player has won, False otherwise
        """
        return self._win

    @property
    def lose(self) -> bool:
        """
        Check if the player has lost the game.
        
        Returns:
            True if the player has lost, False otherwise
        """
        return self._lose

    def update(self, points: int) -> None:
        """
        Update the score by adding points.
        
        Args:
            points: Number of points to add to the score
        """
        self._score += points

    def set_win(self) -> None:
        """
        Set the game state to win.
        """
        self._win = True

    def set_lose(self) -> None:
        """
        Set the game state to lose.
        """
        self._lose = True

    def reset(self) -> None:
        """
        Reset the score and game state.
        """
        self._score = 0
        self._win = False
        self._lose = False