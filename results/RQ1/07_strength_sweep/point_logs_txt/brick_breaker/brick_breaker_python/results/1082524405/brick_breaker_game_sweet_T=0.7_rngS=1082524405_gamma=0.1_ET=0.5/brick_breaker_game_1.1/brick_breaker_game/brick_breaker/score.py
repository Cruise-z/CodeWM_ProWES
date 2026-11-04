"""
Score tracking and game end conditions for the Brick Breaker game.

This module manages the player's score, determines win/loss conditions,
and provides methods for updating and checking game state.
"""

from typing import List


class Score:
    """
    Manages the game score and win/loss conditions.
    
    Tracks the player's points and determines when the game should end
    based on whether all bricks have been destroyed or lives are depleted.
    """

    def __init__(self, initial_score: int = 0, max_lives: int = 3) -> None:
        """
        Initialize a new Score instance.
        
        Args:
            initial_score: Starting score (default: 0)
            max_lives: Maximum number of lives the player has (default: 3)
        """
        self._score = initial_score
        self._lives = max_lives
        self._max_lives = max_lives
        self._bricks_destroyed = 0
        self._total_bricks = 0

    def update(self, bricks_destroyed: int = 0) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks_destroyed: Number of bricks destroyed in the last update (default: 0)
        """
        self._bricks_destroyed += bricks_destroyed
        # Each brick destroyed gives 10 points
        self._score += bricks_destroyed * 10

    def lose_life(self) -> None:
        """Decrease the player's remaining lives by one."""
        self._lives -= 1

    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            The current score value
        """
        return self._score

    def get_lives(self) -> int:
        """
        Get the remaining lives.
        
        Returns:
            The number of remaining lives
        """
        return self._lives

    def get_bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed so far.
        
        Returns:
            The count of destroyed bricks
        """
        return self._bricks_destroyed

    def set_total_bricks(self, total: int) -> None:
        """
        Set the total number of bricks in the game.
        
        Args:
            total: Total number of bricks in the level
        """
        self._total_bricks = total

    def is_game_over(self) -> bool:
        """
        Check if the game is over due to losing all lives.
        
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

    def reset(self) -> None:
        """Reset the score and lives to initial values."""
        self._score = 0
        self._lives = self._max_lives
        self._bricks_destroyed = 0