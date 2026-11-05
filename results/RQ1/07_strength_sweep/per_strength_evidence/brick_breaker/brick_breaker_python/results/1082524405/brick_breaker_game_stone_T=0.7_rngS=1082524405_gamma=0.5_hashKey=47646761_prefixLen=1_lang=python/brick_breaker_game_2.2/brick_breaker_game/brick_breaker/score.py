"""
Score tracking and game end conditions for the Brick Breaker game.

This module manages the player's score and determines win/lose conditions
based on brick destruction and ball loss.
"""

from typing import List


class Score:
    """
    Tracks the player's score and game state in the Brick Breaker game.
    
    This class handles scoring when bricks are destroyed and determines
    if the player has won or lost the game.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score: The starting score for the game
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        self._total_bricks = 0

    @property
    def value(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score
        """
        return self._score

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
        Update the score based on destroyed bricks.
        
        Args:
            bricks: List of all bricks in the game
        """
        # Count destroyed bricks and update score
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        if destroyed_count > self._bricks_destroyed:
            # Calculate points for newly destroyed bricks
            new_points = 0
            for brick in bricks:
                if brick.destroyed and brick not in [b for b in bricks if not b.destroyed]:
                    new_points += brick.points
            
            self._score += new_points
            self._bricks_destroyed = destroyed_count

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
        
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= self._total_bricks

    def is_lose(self, balls_lost: int) -> bool:
        """
        Check if the player has lost the game.
        
        Args:
            balls_lost: Number of balls lost
            
        Returns:
            bool: True if no balls remain, False otherwise
        """
        # Assuming game ends when all balls are lost (this would be determined by game logic)
        # For now we'll just return False as this depends on game state not tracked here
        return balls_lost <= 0