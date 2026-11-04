"""
Score tracking and game outcome rules for the brick breaker game.

This module defines the Score class which handles scoring logic,
win/loss conditions, and game state management.
"""

from typing import Optional


class Score:
    """Tracks the player's score and determines game outcomes."""

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize the score tracker.

        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._lives = 3
        self._game_over = False
        self._win = False

    @property
    def value(self) -> int:
        """
        Get the current score.

        Returns:
            The current score value
        """
        return self._score

    @property
    def lives(self) -> int:
        """
        Get the number of remaining lives.

        Returns:
            The number of remaining lives
        """
        return self._lives

    @property
    def game_over(self) -> bool:
        """
        Check if the game is over.

        Returns:
            True if the game is over, False otherwise
        """
        return self._game_over

    @property
    def win(self) -> bool:
        """
        Check if the player has won.

        Returns:
            True if the player has won, False otherwise
        """
        return self._win

    def update(self, points: int = 10) -> None:
        """
        Update the score by adding points.

        Args:
            points: Points to add to the score (default: 10)
        """
        self._score += points

    def lose_life(self) -> None:
        """
        Decrease the number of lives by one.
        
        Sets game_over to True if no lives remain.
        """
        self._lives -= 1
        if self._lives <= 0:
            self._game_over = True

    def check_win_condition(self, bricks_destroyed: int, total_bricks: int) -> None:
        """
        Check if the player has won the game.

        Args:
            bricks_destroyed: Number of bricks destroyed so far
            total_bricks: Total number of bricks in the level
        """
        if bricks_destroyed >= total_bricks:
            self._win = True
            self._game_over = True

    def reset(self) -> None:
        """
        Reset the score, lives, and game state.
        """
        self._score = 0
        self._lives = 3
        self._game_over = False
        self._win = False