"""Score management for the brick breaker game."""

from typing import Optional


class Score:
    """Manages the score and game state in the brick breaker game."""

    def __init__(self, initial_score: int = 0):
        """Initialize the score manager.

        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._max_score = 0
        self._game_over = False
        self._win = False

    def update(self, points: int) -> None:
        """Update the score by adding points.

        Args:
            points: Number of points to add to the current score
        """
        self._score += points
        if self._score > self._max_score:
            self._max_score = self._score

    def get_score(self) -> int:
        """Get the current score.

        Returns:
            The current score value
        """
        return self._score

    def get_max_score(self) -> int:
        """Get the maximum score achieved.

        Returns:
            The highest score achieved so far
        """
        return self._max_score

    def set_game_over(self) -> None:
        """Set the game over state."""
        self._game_over = True

    def is_game_over(self) -> bool:
        """Check if the game is over.

        Returns:
            True if the game is over, False otherwise
        """
        return self._game_over

    def set_win(self) -> None:
        """Set the win state."""
        self._win = True

    def is_win(self) -> bool:
        """Check if the player has won.

        Returns:
            True if the player has won, False otherwise
        """
        return self._win

    def reset(self) -> None:
        """Reset the score and game state."""
        self._score = 0
        self._max_score = 0
        self._game_over = False
        self._win = False