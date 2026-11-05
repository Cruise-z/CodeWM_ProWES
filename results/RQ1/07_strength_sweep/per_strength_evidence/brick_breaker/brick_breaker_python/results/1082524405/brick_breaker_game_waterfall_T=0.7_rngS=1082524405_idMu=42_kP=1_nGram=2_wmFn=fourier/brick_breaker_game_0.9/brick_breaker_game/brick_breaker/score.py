"""
Score tracking and win/loss conditions for the Brick Breaker game.

This module manages the player's score and determines game end conditions.
"""

from typing import List


class Score:
    """
    Tracks the player's score and manages game end conditions.
    
    The score increases when bricks are destroyed and decreases when the ball 
    is lost. The game ends when all bricks are destroyed or when the player 
    runs out of lives.
    """

    def __init__(self, initial_score: int = 0, lives: int = 3):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score: Starting score (default: 0)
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
            int: The number of bricks destroyed
        """
        return self._bricks_destroyed

    @property
    def total_bricks(self) -> int:
        """
        Get the total number of bricks in the game.
        
        Returns:
            int: The total number of bricks
        """
        return self._total_bricks

    def update(self, points: int, brick_destroyed: bool = False) -> None:
        """
        Update the score with points earned from destroying bricks.
        
        Args:
            points: Points to add to the score
            brick_destroyed: Whether a brick was destroyed (default: False)
        """
        self._score += points
        if brick_destroyed:
            self._bricks_destroyed += 1

    def lose_life(self) -> None:
        """
        Decrease the player's lives by one.
        """
        self._lives -= 1

    def set_total_bricks(self, count: int) -> None:
        """
        Set the total number of bricks in the game.
        
        Args:
            count: Total number of bricks
        """
        self._total_bricks = count

    def is_game_won(self) -> bool:
        """
        Check if the game has been won.
        
        Returns:
            bool: True if all bricks have been destroyed, False otherwise
        """
        return self._bricks_destroyed >= self._total_bricks

    def is_game_over(self) -> bool:
        """
        Check if the game is over (no lives remaining).
        
        Returns:
            bool: True if no lives remain, False otherwise
        """
        return self._lives <= 0