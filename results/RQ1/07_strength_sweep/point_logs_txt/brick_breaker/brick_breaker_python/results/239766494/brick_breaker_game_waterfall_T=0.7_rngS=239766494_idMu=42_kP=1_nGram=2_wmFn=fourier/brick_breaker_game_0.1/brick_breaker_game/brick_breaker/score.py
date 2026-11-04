"""Score tracking and game end conditions for the brick breaker game."""

from typing import Tuple


class Score:
    """Tracks the player's score and determines game end conditions."""

    def __init__(self, initial_score: int = 0):
        """Initialize the score tracker.

        Args:
            initial_score: The starting score value.
        """
        self._score = initial_score

    def update(self, points: int) -> None:
        """Add points to the current score.

        Args:
            points: The number of points to add.
        """
        self._score += points

    def get_score(self) -> int:
        """Get the current score.

        Returns:
            The current score value.
        """
        return self._score

    def is_game_won(self, total_bricks: int, destroyed_bricks: int) -> bool:
        """Check if the game has been won.

        Args:
            total_bricks: Total number of bricks in the game.
            destroyed_bricks: Number of bricks that have been destroyed.

        Returns:
            True if all bricks have been destroyed, False otherwise.
        """
        return destroyed_bricks >= total_bricks

    def is_game_lost(self, lives: int) -> bool:
        """Check if the game has been lost.

        Args:
            lives: Current number of lives remaining.

        Returns:
            True if no lives remain, False otherwise.
        """
        return lives <= 0

    def get_game_state(self, total_bricks: int, destroyed_bricks: int, lives: int) -> Tuple[bool, bool]:
        """Get the current game state (win/lose).

        Args:
            total_bricks: Total number of bricks in the game.
            destroyed_bricks: Number of bricks that have been destroyed.
            lives: Current number of lives remaining.

        Returns:
            A tuple containing (is_won, is_lost) where:
            - is_won: True if the game has been won.
            - is_lost: True if the game has been lost.
        """
        is_won = self.is_game_won(total_bricks, destroyed_bricks)
        is_lost = self.is_game_lost(lives)
        return (is_won, is_lost)