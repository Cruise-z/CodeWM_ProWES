"""
Score tracking and game end conditions for the Brick Breaker game.

This module manages the player's score and determines win/lose conditions
based on the number of bricks destroyed and lives remaining.
"""

from typing import List
from .brick import Brick


class Score:
    """
    Tracks the player's score and game state in the Brick Breaker game.
    
    This class handles scoring when bricks are destroyed and determines
    whether the player has won or lost the game.
    """

    def __init__(self, initial_lives: int = 3):
        """
        Initialize a new Score instance.
        
        Args:
            initial_lives (int): Number of lives the player starts with (default: 3).
        """
        self._score = 0
        self._lives = initial_lives
        self._bricks_destroyed = 0
        self._total_bricks = 0

    def update(self, bricks: List[Brick]) -> None:
        """
        Update the score based on destroyed bricks and check game end conditions.
        
        Args:
            bricks (List[Brick]): List of all bricks in the game.
        """
        # Count destroyed bricks
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        
        # Update score if new bricks were destroyed
        if destroyed_count > self._bricks_destroyed:
            # Calculate points for newly destroyed bricks
            new_destroyed = destroyed_count - self._bricks_destroyed
            self._score += new_destroyed * 10  # 10 points per brick
            self._bricks_destroyed = destroyed_count
            
        # Update total bricks count
        self._total_bricks = len(bricks)

    def lose_life(self) -> None:
        """
        Decrease the player's lives by one.
        """
        self._lives -= 1

    def is_game_over(self) -> bool:
        """
        Check if the game is over (player has no lives left).
        
        Returns:
            bool: True if game is over, False otherwise.
        """
        return self._lives <= 0

    def is_win(self) -> bool:
        """
        Check if the player has won (all bricks destroyed).
        
        Returns:
            bool: True if player has won, False otherwise.
        """
        return self._bricks_destroyed >= self._total_bricks and self._total_bricks > 0

    @property
    def score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: Current score.
        """
        return self._score

    @property
    def lives(self) -> int:
        """
        Get the remaining lives.
        
        Returns:
            int: Remaining lives.
        """
        return self._lives

    @property
    def bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.
        
        Returns:
            int: Number of bricks destroyed.
        """
        return self._bricks_destroyed

    @property
    def total_bricks(self) -> int:
        """
        Get the total number of bricks in the game.
        
        Returns:
            int: Total number of bricks.
        """
        return self._total_bricks