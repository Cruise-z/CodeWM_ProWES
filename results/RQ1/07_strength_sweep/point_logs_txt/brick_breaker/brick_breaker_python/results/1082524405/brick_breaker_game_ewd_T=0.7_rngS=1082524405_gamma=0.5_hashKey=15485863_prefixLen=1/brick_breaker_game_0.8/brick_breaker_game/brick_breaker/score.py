"""
Score tracking and game end conditions for the Brick Breaker game.

This module manages the player's score and determines win/loss conditions
based on the number of bricks destroyed.
"""

from typing import List


class Score:
    """
    Tracks the player's score and game state in the Brick Breaker game.
    
    This class handles score updates, win/loss conditions, and game status
    based on brick destruction progress.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score (int): The starting score for the game (default: 0).
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        self._total_bricks = 0

    def update(self, bricks: List['Brick']) -> None:
        """
        Update the score based on destroyed bricks.
        
        This method checks which bricks have been destroyed and awards points
        accordingly. It also tracks the total number of bricks and updates
        the internal count of destroyed bricks.
        
        Args:
            bricks (List[Brick]): A list of all bricks in the game.
        """
        # Count destroyed bricks and accumulate points
        destroyed_count = 0
        for brick in bricks:
            if brick.destroyed:
                destroyed_count += 1
                self._score += brick.points
        
        self._bricks_destroyed = destroyed_count
        self._total_bricks = len(bricks)

    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score of the player.
        """
        return self._score

    def get_bricks_destroyed(self) -> int:
        """
        Get the number of bricks that have been destroyed.
        
        Returns:
            int: The count of destroyed bricks.
        """
        return self._bricks_destroyed

    def get_total_bricks(self) -> int:
        """
        Get the total number of bricks in the game.
        
        Returns:
            int: The total count of bricks.
        """
        return self._total_bricks

    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        A win occurs when all bricks have been destroyed.
        
        Returns:
            bool: True if all bricks are destroyed, False otherwise.
        """
        return self._bricks_destroyed == self._total_bricks

    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.
        
        A loss condition is not explicitly defined in this implementation,
        but could be extended to check for lives or ball loss conditions.
        Currently always returns False.
        
        Returns:
            bool: Always returns False in this implementation.
        """
        # Placeholder for potential loss conditions
        # Could check for remaining lives, ball loss, etc.
        return False