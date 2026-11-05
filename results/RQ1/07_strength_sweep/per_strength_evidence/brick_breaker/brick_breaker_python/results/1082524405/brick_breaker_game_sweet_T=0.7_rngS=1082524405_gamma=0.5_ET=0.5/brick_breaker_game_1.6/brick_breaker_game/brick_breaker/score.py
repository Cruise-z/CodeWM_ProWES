"""
Score tracking and game end conditions for the Brick Breaker game.

This module defines the Score class which handles the scoring system,
checking win/loss conditions, and updating the player's score.
"""

from typing import Optional


class Score:
    """Tracks the player's score and game state in the Brick Breaker game."""

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize the score tracker.

        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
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

    def check_win_condition(self, bricks_destroyed: int, total_bricks: int) -> None:
        """
        Check if the player has won the game.

        Args:
            bricks_destroyed: Number of bricks destroyed so far
            total_bricks: Total number of bricks in the game
        """
        if bricks_destroyed >= total_bricks:
            self._win = True
            self._game_over = True

    def check_loss_condition(self, lives: int) -> None:
        """
        Check if the player has lost the game.

        Args:
            lives: Number of remaining lives
        """
        if lives <= 0:
            self._game_over = True
            self._win = False