"""Score tracking and win/loss conditions for the brick breaker game."""

from typing import Optional


class Score:
    """Tracks the player's score and determines game end conditions."""

    def __init__(self, initial_score: int = 0):
        """Initialize the score tracker.
        
        Args:
            initial_score: The starting score value
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        self._max_bricks = 0

    def update(self, bricks_destroyed: int = 1) -> None:
        """Update the score based on bricks destroyed.
        
        Args:
            bricks_destroyed: Number of bricks destroyed in the last event
        """
        self._bricks_destroyed += bricks_destroyed
        self._score += bricks_destroyed * 10

    def get_score(self) -> int:
        """Get the current score.
        
        Returns:
            The current score value
        """
        return self._score

    def set_max_bricks(self, count: int) -> None:
        """Set the total number of bricks in the game.
        
        Args:
            count: Total number of bricks
        """
        self._max_bricks = count

    def is_win(self) -> bool:
        """Check if the player has won the game.
        
        Returns:
            True if all bricks have been destroyed, False otherwise
        """
        return self._max_bricks > 0 and self._bricks_destroyed >= self._max_bricks

    def is_loss(self, lives: int) -> bool:
        """Check if the player has lost the game.
        
        Args:
            lives: Current number of lives remaining
            
        Returns:
            True if no lives remain, False otherwise
        """
        return lives <= 0

    def reset(self) -> None:
        """Reset the score and brick counters."""
        self._score = 0
        self._bricks_destroyed = 0
        self._max_bricks = 0