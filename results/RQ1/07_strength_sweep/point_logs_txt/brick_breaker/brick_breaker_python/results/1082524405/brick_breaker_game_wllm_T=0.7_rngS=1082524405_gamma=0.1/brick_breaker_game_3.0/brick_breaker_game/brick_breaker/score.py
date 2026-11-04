"""
Score tracking and game state management for the Brick Breaker game.

This module handles the scoring system, win/lose conditions,
and overall game state management.
"""

from typing import List


class Score:
    """
    Manages the score and game state for the Brick Breaker game.
    
    This class tracks the player's score, determines win/lose conditions,
    and manages the overall game state.
    """

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize a new Score instance.
        
        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._game_won = False
        self._game_lost = False

    def update(self, points: int) -> None:
        """
        Update the score by adding points.
        
        Args:
            points: Number of points to add to the current score
        """
        self._score += points

    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            The current score value
        """
        return self._score

    def set_game_won(self) -> None:
        """
        Set the game state to won.
        """
        self._game_won = True

    def set_game_lost(self) -> None:
        """
        Set the game state to lost.
        """
        self._game_lost = True

    def is_game_won(self) -> bool:
        """
        Check if the game has been won.
        
        Returns:
            True if the game is won, False otherwise
        """
        return self._game_won

    def is_game_lost(self) -> bool:
        """
        Check if the game has been lost.
        
        Returns:
            True if the game is lost, False otherwise
        """
        return self._game_lost

    def reset(self) -> None:
        """
        Reset the score and game state.
        """
        self._score = 0
        self._game_won = False
        self._game_lost = False