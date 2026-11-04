"""
Score tracking and win/loss rules for the brick breaker game.

This module defines the Score class which handles the scoring system,
determining when the player wins or loses the game.
"""

from typing import List


class Score:
    """Tracks the score and game state for the brick breaker game."""

    def __init__(self, initial_score: int = 0):
        """
        Initialize the score tracker.

        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._lives = 3
        self._bricks_destroyed = 0

    @property
    def value(self) -> int:
        """
        Get the current score.

        Returns:
            Current score value
        """
        return self._score

    @property
    def lives(self) -> int:
        """
        Get the remaining lives.

        Returns:
            Remaining lives count
        """
        return self._lives

    @property
    def bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.

        Returns:
            Number of bricks destroyed
        """
        return self._bricks_destroyed

    def update(self, bricks: List['Brick']) -> None:
        """
        Update the score based on destroyed bricks and check game state.

        Args:
            bricks: List of all bricks in the game
        """
        # Count destroyed bricks
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        
        # Update bricks destroyed counter
        self._bricks_destroyed = destroyed_count
        
        # Update score based on destroyed bricks (10 points per brick)
        self._score = destroyed_count * 10
        
        # Check win condition
        if destroyed_count == len(bricks) and len(bricks) > 0:
            # All bricks destroyed - player wins
            pass  # Win condition handled by game loop
        
        # Check lose condition
        if self._lives <= 0:
            # No more lives - player loses
            pass  # Lose condition handled by game loop

    def lose_life(self) -> None:
        """
        Decrease the player's lives by one.
        """
        self._lives -= 1

    def reset(self) -> None:
        """
        Reset the score, lives, and bricks destroyed count.
        """
        self._score = 0
        self._lives = 3
        self._bricks_destroyed = 0