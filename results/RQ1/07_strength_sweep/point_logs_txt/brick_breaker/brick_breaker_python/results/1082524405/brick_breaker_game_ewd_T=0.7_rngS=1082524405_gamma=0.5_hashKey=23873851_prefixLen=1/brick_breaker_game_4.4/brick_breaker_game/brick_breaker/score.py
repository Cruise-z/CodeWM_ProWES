"""Score tracking and win/loss conditions for the Brick Breaker game."""

from typing import List


class Score:
    """Tracks the player's score and determines game end conditions."""

    def __init__(self, initial_score: int = 0):
        """Initialize the score tracker.

        Args:
            initial_score: The starting score for the game.
        """
        self._current_score = initial_score
        self._bricks_destroyed = 0

    @property
    def current_score(self) -> int:
        """Get the current score."""
        return self._current_score

    @property
    def bricks_destroyed(self) -> int:
        """Get the number of bricks destroyed."""
        return self._bricks_destroyed

    def update(self, bricks: List['Brick']) -> None:
        """Update the score based on destroyed bricks.

        Args:
            bricks: List of all bricks in the game.
        """
        # Count destroyed bricks
        destroyed_count = sum(1 for brick in bricks if brick.is_destroyed)
        
        # Update score only if new bricks were destroyed
        if destroyed_count > self._bricks_destroyed:
            # Simple scoring: 10 points per brick
            self._current_score += (destroyed_count - self._bricks_destroyed) * 10
            self._bricks_destroyed = destroyed_count

    def is_win(self, total_bricks: int) -> bool:
        """Check if the player has won the game.

        Args:
            total_bricks: Total number of bricks in the game.

        Returns:
            True if all bricks have been destroyed, False otherwise.
        """
        return self._bricks_destroyed >= total_bricks

    def is_loss(self) -> bool:
        """Check if the player has lost the game.

        Returns:
            Currently always returns False since loss conditions aren't defined
            in the current game design. This could be extended with lives or
            ball loss conditions in future implementations.
        """
        # Placeholder for potential loss conditions
        # For now, assume player doesn't lose unless explicitly defined
        return False