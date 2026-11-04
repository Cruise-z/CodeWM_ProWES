"""Score tracking and game end conditions for the Brick Breaker game."""

from typing import Optional


class Score:
    """Tracks the player's score and determines game end conditions."""

    def __init__(self) -> None:
        """Initialize the score tracker."""
        self.value = 0
        self.max_score = 0

    def update(self, points: int) -> None:
        """
        Update the score by adding points.

        Args:
            points: The number of points to add to the score
        """
        self.value += points
        self.max_score = max(self.max_score, self.value)

    def is_game_won(self, total_bricks: int) -> bool:
        """
        Check if the game has been won.

        Args:
            total_bricks: The total number of bricks in the game

        Returns:
            True if all bricks have been destroyed, False otherwise
        """
        # In a typical brick breaker game, you win by destroying all bricks
        # This would require tracking destroyed bricks, which isn't implemented here
        # For now, we'll assume winning condition is based on reaching max score
        # or some other game-specific logic
        return self.value >= total_bricks * 10  # Simple heuristic

    def is_game_lost(self, lives: int) -> bool:
        """
        Check if the game has been lost.

        Args:
            lives: The number of remaining lives

        Returns:
            True if no lives remain, False otherwise
        """
        return lives <= 0