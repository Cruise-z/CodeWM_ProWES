"""
Score tracking and game end conditions for the Brick Breaker game.

This module defines the Score class which handles the scoring system
and determines when the player wins or loses the game.
"""

from typing import Optional


class Score:
    """Tracks the player's score and game state in the Brick Breaker game."""

    def __init__(self, initial_points: int = 0) -> None:
        """
        Initialize the score tracker.

        Args:
            initial_points: Starting points for the player (default: 0)
        """
        self._points = initial_points
        self._game_over = False
        self._win = False

    @property
    def points(self) -> int:
        """
        Get the current score.

        Returns:
            The current point value
        """
        return self._points

    @property
    def game_over(self) -> bool:
        """
        Check if the game has ended.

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

    def update(self, points: int) -> None:
        """
        Update the score by adding points.

        Args:
            points: Points to add to the current score
        """
        self._points += points

    def lose_game(self) -> None:
        """
        End the game as a loss.
        """
        self._game_over = True
        self._win = False

    def win_game(self) -> None:
        """
        End the game as a win.
        """
        self._game_over = True
        self._win = True

    def reset(self) -> None:
        """
        Reset the score and game state.
        """
        self._points = 0
        self._game_over = False
        self._win = False