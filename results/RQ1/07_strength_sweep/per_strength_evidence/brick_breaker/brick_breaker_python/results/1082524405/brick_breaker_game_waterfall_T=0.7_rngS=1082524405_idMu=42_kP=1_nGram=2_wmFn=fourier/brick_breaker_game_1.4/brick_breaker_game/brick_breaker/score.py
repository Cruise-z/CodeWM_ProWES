"""
Score tracking and win/loss conditions for the Brick Breaker game.

This module manages the player's score and determines game end conditions
such as winning when all bricks are destroyed or losing when lives are exhausted.
"""

from typing import List


class Score:
    """
    Tracks the player's score and game state in the Brick Breaker game.
    
    This class manages the current score, lives, and determines whether
    the player has won or lost the game based on game rules.
    """

    def __init__(self, initial_score: int = 0, initial_lives: int = 3):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score (int): Starting score (default: 0).
            initial_lives (int): Starting number of lives (default: 3).
        """
        self._score = initial_score
        self._lives = initial_lives
        self._bricks_destroyed = 0
        self._total_bricks = 0

    def update(self, bricks: List['Brick']) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks (List[Brick]): List of all bricks in the game.
        """
        # Count destroyed bricks
        destroyed_count = sum(1 for brick in bricks if brick.is_destroyed())
        
        # Only update if there's a change
        if destroyed_count > self._bricks_destroyed:
            # Calculate points from newly destroyed bricks
            points_gained = 0
            for brick in bricks:
                if brick.is_destroyed() and not brick.is_destroyed():
                    points_gained += brick.get_points()
            
            self._score += points_gained
            self._bricks_destroyed = destroyed_count

    def add_points(self, points: int) -> None:
        """
        Add points to the current score.
        
        Args:
            points (int): Points to add to the score.
        """
        self._score += points

    def lose_life(self) -> None:
        """
        Decrease the player's lives by one.
        """
        self._lives -= 1

    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: Current score.
        """
        return self._score

    def get_lives(self) -> int:
        """
        Get the remaining lives.
        
        Returns:
            int: Remaining lives.
        """
        return self._lives

    def get_bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed so far.
        
        Returns:
            int: Number of destroyed bricks.
        """
        return self._bricks_destroyed

    def set_total_bricks(self, count: int) -> None:
        """
        Set the total number of bricks in the game.
        
        Args:
            count (int): Total number of bricks.
        """
        self._total_bricks = count

    def is_game_won(self) -> bool:
        """
        Check if the player has won the game.
        
        Returns:
            bool: True if all bricks are destroyed, False otherwise.
        """
        return self._bricks_destroyed >= self._total_bricks

    def is_game_lost(self) -> bool:
        """
        Check if the player has lost the game.
        
        Returns:
            bool: True if no lives remain, False otherwise.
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