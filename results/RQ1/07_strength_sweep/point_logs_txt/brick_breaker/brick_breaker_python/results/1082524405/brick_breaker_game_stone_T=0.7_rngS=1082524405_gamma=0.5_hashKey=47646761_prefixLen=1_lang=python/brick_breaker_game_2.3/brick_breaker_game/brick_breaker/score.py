"""
Score tracking and game end conditions for the Brick Breaker game.

This module manages the player's score and determines win/lose conditions
based on the number of bricks destroyed and lives remaining.
"""

from typing import List
from brick_breaker.brick import Brick


class Score:
    """
    Tracks the player's score and game state in the Brick Breaker game.
    
    This class handles scoring points for brick destruction and determines
    whether the player has won or lost the game.
    """

    def __init__(self, initial_score: int = 0, lives: int = 3):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score (int): Starting score (default: 0).
            lives (int): Number of lives the player starts with (default: 3).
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
            int: The current score.
        """
        return self._score

    @property
    def lives(self) -> int:
        """
        Get the remaining lives.
        
        Returns:
            int: The number of remaining lives.
        """
        return self._lives

    @property
    def bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.
        
        Returns:
            int: The count of destroyed bricks.
        """
        return self._bricks_destroyed

    @property
    def total_bricks(self) -> int:
        """
        Get the total number of bricks in the game.
        
        Returns:
            int: The total count of bricks.
        """
        return self._total_bricks

    def update(self, bricks: List[Brick]) -> None:
        """
        Update the score based on destroyed bricks and check game conditions.
        
        Args:
            bricks (List[Brick]): List of all bricks in the game.
        """
        # Count destroyed bricks
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        
        # Update score if new bricks were destroyed
        if destroyed_count > self._bricks_destroyed:
            # Calculate points based on how many bricks were destroyed since last update
            new_destroyed = destroyed_count - self._bricks_destroyed
            self._score += new_destroyed * 10  # 10 points per brick
            
        self._bricks_destroyed = destroyed_count
        self._total_bricks = len(bricks)

    def lose_life(self) -> None:
        """
        Decrease the player's remaining lives by one.
        
        This method should be called when the ball falls below the paddle.
        """
        self._lives -= 1

    def is_game_over(self) -> bool:
        """
        Check if the game is over due to lack of lives.
        
        Returns:
            bool: True if the player has no lives left, False otherwise.
        """
        return self._lives <= 0

    def is_win(self) -> bool:
        """
        Check if the player has won by destroying all bricks.
        
        Returns:
            bool: True if all bricks are destroyed, False otherwise.
        """
        return self._bricks_destroyed >= self._total_bricks

    def reset(self, initial_score: int = 0, lives: int = 3) -> None:
        """
        Reset the score and game state.
        
        Args:
            initial_score (int): Starting score (default: 0).
            lives (int): Number of lives to start with (default: 3).
        """
        self._score = initial_score
        self._lives = lives
        self._bricks_destroyed = 0
        self._total_bricks = 0