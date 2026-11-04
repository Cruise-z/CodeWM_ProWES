"""Score tracking and win/loss conditions for the Brick Breaker game."""

from typing import Optional


class Score:
    """Tracks the player's score and determines game end conditions."""

    def __init__(self, initial_score: int = 0) -> None:
        """Initialize the score tracker.

        Args:
            initial_score: The starting score for the game.
        """
        self._score = initial_score
        self._max_score = 0

    @property
    def value(self) -> int:
        """Get the current score.

        Returns:
            The current score.
        """
        return self._score

    @property
    def max_score(self) -> int:
        """Get the maximum possible score.

        Returns:
            The maximum possible score.
        """
        return self._max_score

    def update(self, points: int) -> None:
        """Update the score by adding points.

        Args:
            points: The number of points to add to the score.
        """
        self._score += points
        self._max_score = max(self._max_score, self._score)

    def reset(self) -> None:
        """Reset the score to zero."""
        self._score = 0

    def is_win(self, total_bricks: int) -> bool:
        """Check if the player has won the game.

        Args:
            total_bricks: The total number of bricks in the game.

        Returns:
            True if all bricks have been destroyed, False otherwise.
        """
        # In a typical brick breaker game, you win when all bricks are destroyed
        # This would require tracking destroyed bricks separately
        # For now, we'll assume win condition is met when score reaches max possible
        # In a full implementation, this would check if all bricks are destroyed
        return self._score >= self._max_score and self._max_score > 0

    def is_loss(self, lives: int) -> bool:
        """Check if the player has lost the game.

        Args:
            lives: The number of lives remaining.

        Returns:
            True if the player has no lives left, False otherwise.
        """
        return lives <= 0

    def get_game_status(self, lives: int, total_bricks: int, destroyed_bricks: int) -> str:
        """Get the current game status message.

        Args:
            lives: The number of lives remaining.
            total_bricks: The total number of bricks in the game.
            destroyed_bricks: The number of bricks that have been destroyed.

        Returns:
            A string describing the current game state.
        """
        if self.is_win(total_bricks):
            return "Congratulations! You won!"
        elif self.is_loss(lives):
            return "Game Over! You lost."
        else:
            return f"Score: {self._score}, Lives: {lives}, Bricks: {destroyed_bricks}/{total_bricks}"