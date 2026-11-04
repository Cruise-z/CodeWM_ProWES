"""Score and win/loss rules for the brick breaker game."""

from typing import List


class Score:
    """Handles scoring and win/loss conditions for the brick breaker game."""

    def __init__(self, initial_score: int = 0):
        """
        Initialize the score.

        Args:
            initial_score: Starting score value
        """
        self._score = initial_score
        self._max_score = 0

    def update(self, points: int) -> None:
        """
        Update the score with additional points.

        Args:
            points: Points to add to the current score
        """
        self._score += points
        if self._score > self._max_score:
            self._max_score = self._score

    @property
    def value(self) -> int:
        """
        Get the current score.

        Returns:
            Current score value
        """
        return self._score

    @property
    def max_score(self) -> int:
        """
        Get the maximum score achieved.

        Returns:
            Maximum score value
        """
        return self._max_score

    def is_game_over(self, bricks: List['Brick']) -> bool:
        """
        Check if the game is over (all bricks destroyed).

        Args:
            bricks: List of bricks in the game

        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return all(brick.is_destroyed for brick in bricks)

    def is_win(self, bricks: List['Brick']) -> bool:
        """
        Check if the player has won (all bricks destroyed).

        Args:
            bricks: List of bricks in the game

        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return self.is_game_over(bricks)