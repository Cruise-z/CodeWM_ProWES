"""
Score management for the Brick Breaker game.

This module handles the scoring system, including updating scores
when bricks are destroyed and determining win/loss conditions.
"""

from typing import List


class Score:
    """
    Manages the score and game state for the Brick Breaker game.
    
    Tracks the player's score and determines if the player has won
    or lost based on the number of bricks destroyed and lives remaining.
    """

    def __init__(self, initial_score: int = 0, max_lives: int = 3):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score: Starting score (default: 0)
            max_lives: Maximum number of lives the player has (default: 3)
        """
        self._score = initial_score
        self._max_lives = max_lives
        self._lives = max_lives
        self._bricks_destroyed = 0
        self._total_bricks = 0

    def update(self, bricks_destroyed: int = 1) -> None:
        """
        Update the score when bricks are destroyed.
        
        Args:
            bricks_destroyed: Number of bricks destroyed in this update (default: 1)
        """
        self._bricks_destroyed += bricks_destroyed
        self._score += bricks_destroyed * 10  # 10 points per brick

    def lose_life(self) -> None:
        """
        Decrease the player's lives by one.
        
        This is called when the ball falls below the paddle.
        """
        self._lives -= 1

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

    def get_bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed so far.
        
        Returns:
            The number of bricks destroyed
        """
        return self._bricks_destroyed

    def set_total_bricks(self, total: int) -> None:
        """
        Set the total number of bricks in the level.
        
        Args:
            total: Total number of bricks in the level
        """
        self._total_bricks = total

    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        The player wins when all bricks are destroyed.
        
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= self._total_bricks

    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        The game is over when the player runs out of lives.
        
        Returns:
            True if the player has no lives left, False otherwise
        """
        return self._lives <= 0

    def reset(self) -> None:
        """
        Reset the score and game state.
        
        Resets score, lives, and brick counts to initial values.
        """
        self._score = 0
        self._lives = self._max_lives
        self._bricks_destroyed = 0
        self._total_bricks = 0