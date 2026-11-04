"""
Score tracking and win/loss conditions for the Brick Breaker game.

This module manages the player's score and determines game end conditions
based on brick destruction and lives remaining.
"""

from typing import List


class Score:
    """
    Tracks the player's score and game state in the Brick Breaker game.
    
    This class manages the current score, tracks destroyed bricks,
    and determines when the game is won or lost.
    """

    def __init__(self, initial_score: int = 0, lives: int = 3):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score (int): Starting score value (default: 0).
            lives (int): Number of lives the player has (default: 3).
        """
        self._score = initial_score
        self._lives = lives
        self._bricks_destroyed = 0
        self._total_bricks = 0

    def update(self, bricks: List['Brick']) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks (List[Brick]): List of all bricks in the game.
        """
        # Count destroyed bricks
        destroyed_count = sum(1 for brick in bricks if brick.is_collidable() is False)
        
        # Update score if new bricks were destroyed
        if destroyed_count > self._bricks_destroyed:
            # Each brick destroyed gives 10 points
            self._score += (destroyed_count - self._bricks_destroyed) * 10
            self._bricks_destroyed = destroyed_count
            
        # Update total bricks count
        self._total_bricks = len(bricks)

    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score.
        """
        return self._score

    def get_lives(self) -> int:
        """
        Get the number of lives remaining.
        
        Returns:
            int: Number of lives remaining.
        """
        return self._lives

    def lose_life(self) -> None:
        """
        Decrease the player's lives by one.
        """
        self._lives -= 1

    def is_game_won(self) -> bool:
        """
        Check if the game has been won.
        
        Returns:
            bool: True if all bricks have been destroyed, False otherwise.
        """
        return self._total_bricks > 0 and self._bricks_destroyed >= self._total_bricks

    def is_game_over(self) -> bool:
        """
        Check if the game is over (no lives remaining).
        
        Returns:
            bool: True if player has no lives left, False otherwise.
        """
        return self._lives <= 0

    def reset(self) -> None:
        """
        Reset the score and lives to initial values.
        """
        self._score = 0
        self._lives = 3
        self._bricks_destroyed = 0
        self._total_bricks = 0