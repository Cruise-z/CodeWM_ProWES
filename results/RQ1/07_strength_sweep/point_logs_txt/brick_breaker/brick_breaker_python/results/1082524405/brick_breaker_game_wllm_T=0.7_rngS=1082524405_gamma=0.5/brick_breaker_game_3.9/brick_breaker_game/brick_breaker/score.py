"""
Score tracking and game end conditions for the Brick Breaker game.

This module defines the Score class which handles the scoring system
and determines win/lose conditions based on the game progress.
"""

from typing import Optional


class Score:
    """Tracks the player's score and game state in the Brick Breaker game."""

    def __init__(self, initial_points: int = 0) -> None:
        """
        Initialize the score tracker.

        Args:
            initial_points: Starting points for the game (default: 0)
        """
        self._points = initial_points
        self._max_points: Optional[int] = None

    @property
    def points(self) -> int:
        """
        Get the current score.

        Returns:
            The current point value
        """
        return self._points

    @property
    def max_points(self) -> Optional[int]:
        """
        Get the maximum possible points in the game.

        Returns:
            Maximum points if set, otherwise None
        """
        return self._max_points

    def update(self, points: int) -> None:
        """
        Update the score by adding points.

        Args:
            points: Points to add to the current score
        """
        self._points += points

    def set_max_points(self, max_points: int) -> None:
        """
        Set the maximum possible points in the game.

        Args:
            max_points: Maximum points achievable in the game
        """
        self._max_points = max_points

    def is_win(self) -> bool:
        """
        Check if the player has won the game.

        Returns:
            True if all bricks have been destroyed, False otherwise
        """
        return self._max_points is not None and self._points >= self._max_points

    def is_loss(self, lives: int) -> bool:
        """
        Check if the player has lost the game.

        Args:
            lives: Number of remaining lives

        Returns:
            True if no lives remain, False otherwise
        """
        return lives <= 0