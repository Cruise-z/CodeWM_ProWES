"""
Score tracking and game end conditions for the Brick Breaker game.

This module defines the Score class which handles the scoring system,
determining when the player wins or loses the game.
"""

from typing import Tuple


class Score:
    """Tracks the player's score and game state in the Brick Breaker game."""

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize the score tracker.

        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._lives = 3
        self._game_won = False
        self._game_lost = False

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
        Get the remaining lives.

        Returns:
            The number of remaining lives
        """
        return self._lives

    @property
    def game_won(self) -> bool:
        """
        Check if the game has been won.

        Returns:
            True if the game was won, False otherwise
        """
        return self._game_won

    @property
    def game_lost(self) -> bool:
        """
        Check if the game has been lost.

        Returns:
            True if the game was lost, False otherwise
        """
        return self._game_lost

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
        
        If lives reach zero, mark the game as lost.
        """
        self._lives -= 1
        if self._lives <= 0:
            self._game_lost = True

    def win_game(self) -> None:
        """
        Mark the game as won.
        """
        self._game_won = True

    def reset(self) -> None:
        """
        Reset the score, lives, and game state.
        """
        self._score = 0
        self._lives = 3
        self._game_won = False
        self._game_lost = False