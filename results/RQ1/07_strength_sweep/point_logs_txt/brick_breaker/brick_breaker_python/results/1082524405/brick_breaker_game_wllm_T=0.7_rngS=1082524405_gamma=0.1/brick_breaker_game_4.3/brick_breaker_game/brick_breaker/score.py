"""
Score tracking and game state management for the Brick Breaker game.

This module handles the scoring system and determines win/lose conditions
based on the number of bricks destroyed and lives remaining.
"""

from typing import List


class Score:
    """
    Manages the game score and win/lose conditions.
    
    Tracks points earned from destroying bricks and monitors game state
    such as remaining lives and whether the player has won or lost.
    """

    def __init__(self, initial_lives: int = 3) -> None:
        """
        Initialize a new Score instance.
        
        Args:
            initial_lives: Number of lives the player starts with (default: 3)
        """
        self._score = 0
        self._lives = initial_lives
        self._bricks_destroyed = 0
        self._total_bricks = 0

    def update(self, bricks: List['Brick']) -> None:
        """
        Update the score based on destroyed bricks and check game state.
        
        Args:
            bricks: List of brick objects to check for destruction
        """
        # Count destroyed bricks and update score
        destroyed_count = sum(1 for brick in bricks if brick.is_destroyed())
        
        # Only update if we have new destroyed bricks
        if destroyed_count > self._bricks_destroyed:
            # Award points for each destroyed brick (10 points per brick)
            points_earned = (destroyed_count - self._bricks_destroyed) * 10
            self._score += points_earned
            
            # Update the count of destroyed bricks
            self._bricks_destroyed = destroyed_count

    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            The current score
        """
        return self._score

    def get_lives(self) -> int:
        """
        Get the remaining lives.
        
        Returns:
            The number of remaining lives
        """
        return self._lives

    def lose_life(self) -> None:
        """
        Decrease the player's lives by one.
        """
        self._lives -= 1

    def is_game_over(self) -> bool:
        """
        Check if the game is over (no lives remaining).
        
        Returns:
            True if game is over, False otherwise
        """
        return self._lives <= 0

    def is_win(self, total_bricks: int) -> bool:
        """
        Check if the player has won (all bricks destroyed).
        
        Args:
            total_bricks: Total number of bricks in the level
            
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= total_bricks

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