"""
Score tracking and game state rules for the Brick Breaker game.

This module contains the Score class which handles scoring logic
and determines win/lose conditions based on game progress.
"""

from typing import Tuple


class Score:
    """Tracks the player's score and game state in the Brick Breaker game."""

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize the score tracker with an optional starting score.

        Args:
            initial_score: The initial score value (default: 0)
        """
        self._current_score = initial_score
        self._max_score = 0

    @property
    def current_score(self) -> int:
        """
        Get the current score.

        Returns:
            The current score value
        """
        return self._current_score

    @property
    def max_score(self) -> int:
        """
        Get the maximum possible score.

        Returns:
            The maximum score value
        """
        return self._max_score

    def update(self, points: int) -> None:
        """
        Update the score by adding points.

        Args:
            points: Number of points to add to the current score
        """
        self._current_score += points
        self._max_score = max(self._max_score, self._current_score)

    def is_win(self, destroyed_bricks: int, total_bricks: int) -> bool:
        """
        Determine if the player has won the game.

        Args:
            destroyed_bricks: Number of bricks that have been destroyed
            total_bricks: Total number of bricks in the game

        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return destroyed_bricks >= total_bricks

    def is_lose(self, lives: int) -> bool:
        """
        Determine if the player has lost the game.

        Args:
            lives: Number of remaining lives

        Returns:
            True if no lives remain, False otherwise
        """
        return lives <= 0