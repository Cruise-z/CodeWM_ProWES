"""
Score management for the Brick Breaker game.

This module defines the Score class responsible for tracking and updating
the player's score throughout the game.
"""

from typing import Union


class Score:
    """Manages the score for the Brick Breaker game."""

    def __init__(self, initial_value: int = 0) -> None:
        """
        Initialize the score with an optional initial value.

        Args:
            initial_value: Starting score value (default: 0)
        """
        self._value = initial_value

    @property
    def value(self) -> int:
        """
        Get the current score value.

        Returns:
            Current score value
        """
        return self._value

    def update(self, points: Union[int, float]) -> None:
        """
        Update the score by adding points.

        Args:
            points: Points to add to the score
        """
        self._value += int(points)

    def reset(self) -> None:
        """
        Reset the score to zero.
        """
        self._value = 0

    def get_formatted_score(self, prefix: str = "Score: ") -> str:
        """
        Get the score as a formatted string.

        Args:
            prefix: Text to prepend to the score (default: "Score: ")

        Returns:
            Formatted score string
        """
        return f"{prefix}{self._value}"