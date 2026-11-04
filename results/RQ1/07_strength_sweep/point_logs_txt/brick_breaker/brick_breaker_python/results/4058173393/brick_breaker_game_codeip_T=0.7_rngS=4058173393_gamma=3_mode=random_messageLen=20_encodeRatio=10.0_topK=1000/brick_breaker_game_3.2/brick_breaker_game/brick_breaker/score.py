"""Score tracking and win/lose conditions for the Brick Breaker game."""

from typing import List
from brick_breaker.brick import Brick


class Score:
    """Tracks the player's score and determines win/lose conditions."""

    def __init__(self, initial_score: int = 0):
        """Initialize the score tracker.

        Args:
            initial_score: The starting score value
        """
        self._score = initial_score
        self._bricks_destroyed = 0

    def update(self, bricks: List[Brick]) -> None:
        """Update the score based on destroyed bricks.

        Args:
            bricks: List of all bricks in the game
        """
        destroyed_count = sum(1 for brick in bricks if brick.is_destroyed())
        self._bricks_destroyed = destroyed_count
        self._score = self._bricks_destroyed * 10  # 10 points per brick

    def get_score(self) -> int:
        """Get the current score.

        Returns:
            The current score value
        """
        return self._score

    def get_bricks_destroyed(self) -> int:
        """Get the number of bricks destroyed.

        Returns:
            Number of bricks that have been destroyed
        """
        return self._bricks_destroyed

    def is_win(self, total_bricks: int) -> bool:
        """Check if the player has won the game.

        Args:
            total_bricks: Total number of bricks in the game

        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= total_bricks

    def is_lose(self, lives: int) -> bool:
        """Check if the player has lost the game.

        Args:
            lives: Current number of lives remaining

        Returns:
            True if no lives remain, False otherwise
        """
        return lives <= 0