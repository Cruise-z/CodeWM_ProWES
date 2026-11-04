"""
Score tracking and game state management for the Brick Breaker game.

This module handles the scoring system, win/lose conditions,
and game state management for the Brick Breaker game.
"""

from typing import List


class Score:
    """
    Manages the score and game state for the Brick Breaker game.
    
    Tracks points earned by destroying bricks and determines
    win/lose conditions based on remaining bricks and lives.
    """

    def __init__(self, initial_score: int = 0, initial_lives: int = 3) -> None:
        """
        Initialize a new Score instance.
        
        Args:
            initial_score: Starting score value (default: 0)
            initial_lives: Starting number of lives (default: 3)
        """
        self._score = initial_score
        self._lives = initial_lives
        self._bricks_destroyed = 0
        self._total_bricks = 0

    def update(self, bricks: List['Brick']) -> None:
        """
        Update the score based on destroyed bricks and check game state.
        
        Args:
            bricks: List of all bricks in the game
        """
        # Count destroyed bricks
        destroyed_count = sum(1 for brick in bricks if brick.is_destroyed())
        
        # Update bricks destroyed counter
        self._bricks_destroyed = destroyed_count
        
        # Update total bricks if not already set
        if self._total_bricks == 0:
            self._total_bricks = len(bricks)
        
        # Update score based on destroyed bricks
        # Each brick gives 10 points
        self._score = destroyed_count * 10

    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            Current score value
        """
        return self._score

    def get_lives(self) -> int:
        """
        Get the remaining lives.
        
        Returns:
            Remaining lives count
        """
        return self._lives

    def lose_life(self) -> None:
        """
        Decrease the number of lives by one.
        """
        self._lives -= 1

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

    def reset(self, initial_lives: int = 3) -> None:
        """
        Reset the score and game state.
        
        Args:
            initial_lives: Number of lives to reset to (default: 3)
        """
        self._score = 0
        self._lives = initial_lives
        self._bricks_destroyed = 0
        self._total_bricks = 0