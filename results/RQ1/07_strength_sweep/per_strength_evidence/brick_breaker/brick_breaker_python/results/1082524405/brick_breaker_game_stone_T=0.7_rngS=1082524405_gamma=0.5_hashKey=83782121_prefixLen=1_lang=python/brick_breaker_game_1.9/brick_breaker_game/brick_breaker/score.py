"""
Score tracking and game end conditions for the Brick Breaker game.

This module manages the player's score and determines win/loss conditions
based on the number of destroyed bricks.
"""

from typing import Optional


class Score:
    """
    Manages the player's score and game end conditions.
    
    The score increases when bricks are destroyed and decreases when
    the ball is lost. The game ends when all bricks are destroyed
    (win condition) or when the ball is lost too many times (loss condition).
    """

    def __init__(self, initial_score: int = 0, max_lives: int = 3):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score: Starting score value (default: 0)
            max_lives: Maximum number of lives before game over (default: 3)
        """
        self._value = initial_score
        self._max_lives = max_lives
        self._lives = max_lives
        self._bricks_destroyed = 0
        self._total_bricks = 0

    @property
    def value(self) -> int:
        """
        Get the current score value.
        
        Returns:
            int: Current score
        """
        return self._value

    @property
    def lives(self) -> int:
        """
        Get the remaining lives.
        
        Returns:
            int: Remaining lives
        """
        return self._lives

    @property
    def bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.
        
        Returns:
            int: Number of destroyed bricks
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

    def update(self, points: int = 10) -> None:
        """
        Update the score by adding points.
        
        Args:
            points: Points to add to the score (default: 10)
        """
        self._value += points

    def lose_life(self) -> None:
        """
        Decrease the number of remaining lives.
        
        This is called when the ball is lost.
        """
        self._lives -= 1

    def increment_bricks_destroyed(self) -> None:
        """
        Increment the count of destroyed bricks.
        
        This should be called whenever a brick is destroyed.
        """
        self._bricks_destroyed += 1

    def set_total_bricks(self, count: int) -> None:
        """
        Set the total number of bricks in the game.
        
        Args:
            count: Total number of bricks
        """
        self._total_bricks = count

    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        The player wins when all bricks are destroyed.
        
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= self._total_bricks

    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.
        
        The player loses when they run out of lives.
        
        Returns:
            bool: True if no lives remain, False otherwise
        """
        return self._lives <= 0

    def reset(self) -> None:
        """
        Reset the score and game state.
        
        This resets the score to zero, restores all lives, and
        resets brick counters.
        """
        self._value = 0
        self._lives = self._max_lives
        self._bricks_destroyed = 0
        self._total_bricks = 0