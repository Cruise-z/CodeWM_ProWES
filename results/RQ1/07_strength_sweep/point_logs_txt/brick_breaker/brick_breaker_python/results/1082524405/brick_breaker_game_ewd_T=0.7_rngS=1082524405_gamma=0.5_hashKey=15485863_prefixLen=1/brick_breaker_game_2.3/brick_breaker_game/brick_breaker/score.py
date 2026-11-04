"""
Score tracking and game outcome logic for the brick breaker game.

This module provides the Score class which handles scoring,
win/loss conditions, and game state management.
"""

from typing import Optional


class Score:
    """Tracks the player's score and game outcome conditions."""

    def __init__(self, initial_score: int = 0):
        """
        Initialize the score tracker.

        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._lives = 3
        self._game_over = False
        self._win = False

    def add_points(self, points: int) -> None:
        """
        Add points to the current score.

        Args:
            points: Number of points to add
        """
        self._score += points

    def lose_life(self) -> None:
        """
        Decrease the number of lives by one.
        
        Sets game over state if no lives remain.
        """
        self._lives -= 1
        if self._lives <= 0:
            self._game_over = True

    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            Current score value
        """
        return self._score

    def get_lives(self) -> int:
        """
        Get the remaining lives.
        
        Returns:
            Remaining lives count
        """
        return self._lives

    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if game is over (no lives left), False otherwise
        """
        return self._game_over

    def is_win(self) -> bool:
        """
        Check if the player has won.
        
        Returns:
            True if player has won, False otherwise
        """
        return self._win

    def set_win(self) -> None:
        """
        Set the game state to win.
        """
        self._win = True

    def reset(self) -> None:
        """
        Reset the score, lives, and game state.
        """
        self._score = 0
        self._lives = 3
        self._game_over = False
        self._win = False