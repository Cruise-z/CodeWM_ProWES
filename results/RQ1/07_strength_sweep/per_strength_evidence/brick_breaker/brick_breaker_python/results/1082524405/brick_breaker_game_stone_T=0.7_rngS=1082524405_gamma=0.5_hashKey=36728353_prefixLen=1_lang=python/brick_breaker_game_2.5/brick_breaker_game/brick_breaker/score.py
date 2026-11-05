"""Score tracking and win/loss conditions for the brick breaker game."""

from typing import Optional


class Score:
    """Tracks the player's score and determines game win/loss conditions."""

    def __init__(self, initial_score: int = 0, bricks_to_clear: int = 0):
        """Initialize the score tracker.

        Args:
            initial_score: Starting score value.
            bricks_to_clear: Total number of bricks that need to be cleared to win.
        """
        self._score = initial_score
        self._bricks_to_clear = bricks_to_clear
        self._bricks_destroyed = 0
        self._game_over = False
        self._win = False

    @property
    def value(self) -> int:
        """Get the current score.

        Returns:
            Current score value.
        """
        return self._score

    @property
    def bricks_to_clear(self) -> int:
        """Get the total number of bricks to clear.

        Returns:
            Number of bricks to clear.
        """
        return self._bricks_to_clear

    @property
    def bricks_destroyed(self) -> int:
        """Get the number of destroyed bricks.

        Returns:
            Number of destroyed bricks.
        """
        return self._bricks_destroyed

    @property
    def game_over(self) -> bool:
        """Check if the game is over.

        Returns:
            True if the game is over, False otherwise.
        """
        return self._game_over

    @property
    def win(self) -> bool:
        """Check if the player has won.

        Returns:
            True if the player has won, False otherwise.
        """
        return self._win

    def update(self, points: int = 10, brick_destroyed: bool = False) -> None:
        """Update the score and check game conditions.

        Args:
            points: Points to add to the score.
            brick_destroyed: Whether a brick was destroyed in this update.
        """
        self._score += points
        
        if brick_destroyed:
            self._bricks_destroyed += 1
            
            # Check if all bricks are destroyed
            if self._bricks_destroyed >= self._bricks_to_clear:
                self._win = True
                self._game_over = True

    def lose(self) -> None:
        """Trigger game over condition (player loses)."""
        self._game_over = True
        self._win = False

    def reset(self, initial_score: int = 0, bricks_to_clear: int = 0) -> None:
        """Reset the score tracker to initial state.

        Args:
            initial_score: Starting score value.
            bricks_to_clear: Total number of bricks that need to be cleared to win.
        """
        self._score = initial_score
        self._bricks_to_clear = bricks_to_clear
        self._bricks_destroyed = 0
        self._game_over = False
        self._win = False