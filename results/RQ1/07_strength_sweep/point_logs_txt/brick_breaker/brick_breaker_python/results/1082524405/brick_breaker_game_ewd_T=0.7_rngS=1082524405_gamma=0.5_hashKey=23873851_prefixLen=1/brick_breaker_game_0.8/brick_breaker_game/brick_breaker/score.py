"""
Score tracking and win/loss conditions for the Brick Breaker game.

This module manages the player's score and determines game end conditions
based on brick destruction and ball loss.
"""

from typing import List


class Score:
    """
    Tracks the player's score and game state in the Brick Breaker game.
    
    The score increases when bricks are destroyed and decreases when the
    ball is lost. The game ends when all bricks are destroyed or the ball
    is lost too many times.
    """

    def __init__(self, initial_score: int = 0, max_lives: int = 3) -> None:
        """
        Initialize a new Score instance.
        
        Args:
            initial_score: Starting score value (default: 0)
            max_lives: Maximum number of lives before game over (default: 3)
        """
        self._score = initial_score
        self._lives = max_lives
        self._max_lives = max_lives
        self._bricks_destroyed = 0
        self._total_bricks = 0

    @property
    def score(self) -> int:
        """Get the current score."""
        return self._score

    @property
    def lives(self) -> int:
        """Get the remaining lives."""
        return self._lives

    @property
    def bricks_destroyed(self) -> int:
        """Get the number of bricks destroyed."""
        return self._bricks_destroyed

    @property
    def total_bricks(self) -> int:
        """Get the total number of bricks in the game."""
        return self._total_bricks

    def update(self, bricks: List) -> None:
        """
        Update the score based on destroyed bricks and check game state.
        
        Args:
            bricks: List of brick objects to check for destruction
        """
        # Count destroyed bricks
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        
        # Update bricks destroyed count if needed
        if destroyed_count > self._bricks_destroyed:
            # Calculate points based on how many bricks were just destroyed
            points_earned = (destroyed_count - self._bricks_destroyed) * 10
            self._score += points_earned
            self._bricks_destroyed = destroyed_count

    def lose_life(self) -> None:
        """
        Decrease the player's lives by one.
        
        This should be called when the ball is lost.
        """
        self._lives -= 1

    def reset_lives(self) -> None:
        """Reset the player's lives to the maximum value."""
        self._lives = self._max_lives

    def set_total_bricks(self, count: int) -> None:
        """
        Set the total number of bricks in the game.
        
        Args:
            count: Total number of bricks
        """
        self._total_bricks = count

    def is_game_over(self) -> bool:
        """
        Check if the game is over due to lack of lives.
        
        Returns:
            True if game is over (no lives left), False otherwise
        """
        return self._lives <= 0

    def is_win(self) -> bool:
        """
        Check if the player has won by destroying all bricks.
        
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= self._total_bricks