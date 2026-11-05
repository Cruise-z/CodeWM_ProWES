"""
Score tracking and game end conditions for the Brick Breaker game.

This module handles the scoring system and determines when the game
should end based on win/lose conditions.
"""

from typing import List


class Score:
    """
    Manages the score and game end conditions for the Brick Breaker game.
    
    This class tracks the player's score and determines if the game has been won
    or lost based on the number of bricks destroyed and lives remaining.
    """

    def __init__(self, initial_score: int = 0, lives: int = 3):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score: Starting score for the game (default: 0)
            lives: Number of lives the player starts with (default: 3)
        """
        self._score = initial_score
        self._lives = lives
        self._bricks_destroyed = 0
        self._total_bricks = 0

    @property
    def score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score
        """
        return self._score

    @property
    def lives(self) -> int:
        """
        Get the remaining lives.
        
        Returns:
            int: The number of remaining lives
        """
        return self._lives

    @property
    def bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.
        
        Returns:
            int: Number of bricks destroyed
        """
        return self._bricks_destroyed

    @property
    def total_bricks(self) -> int:
        """
        Get the total number of bricks in the game.
        
        Returns:
            int: Total number of bricks
        """
        return self._total_bricks

    def update(self, bricks: List['Brick']) -> None:
        """
        Update the score based on destroyed bricks and check game end conditions.
        
        Args:
            bricks: List of brick objects in the game
        """
        # Count destroyed bricks and update score
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        self._bricks_destroyed = destroyed_count
        
        # Update total bricks count (only if not already set)
        if self._total_bricks == 0:
            self._total_bricks = len(bricks)
        
        # Update score based on destroyed bricks
        # Each brick gives 10 points
        self._score = destroyed_count * 10

    def lose_life(self) -> None:
        """
        Decrease the player's lives by one.
        
        This method should be called when the ball goes below the paddle.
        """
        self._lives -= 1

    def is_game_over(self) -> bool:
        """
        Check if the game is over due to losing all lives.
        
        Returns:
            bool: True if game is over (no lives left), False otherwise
        """
        return self._lives <= 0

    def is_win(self) -> bool:
        """
        Check if the player has won the game by destroying all bricks.
        
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= self._total_bricks

    def reset(self, initial_score: int = 0, lives: int = 3) -> None:
        """
        Reset the score and game state.
        
        Args:
            initial_score: Starting score for the game (default: 0)
            lives: Number of lives the player starts with (default: 3)
        """
        self._score = initial_score
        self._lives = lives
        self._bricks_destroyed = 0
        self._total_bricks = 0