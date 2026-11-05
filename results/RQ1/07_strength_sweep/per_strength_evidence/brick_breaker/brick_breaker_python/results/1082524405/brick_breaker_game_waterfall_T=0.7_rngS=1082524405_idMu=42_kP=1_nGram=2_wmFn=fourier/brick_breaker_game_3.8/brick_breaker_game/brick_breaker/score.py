"""
Score tracking and win/loss conditions for the brick breaker game.

This module handles the scoring system and determines when the player wins
or loses the game based on brick destruction and ball life count.
"""

from typing import List


class Score:
    """
    Tracks the player's score and game state in the brick breaker game.
    
    This class manages the current score, tracks destroyed bricks, and
    determines win/loss conditions based on game progress.
    """

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize the score tracker.
        
        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        self._max_bricks = 0
        self._lives = 3

    def update(self, bricks: List['Brick']) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks: List of all bricks in the game
        """
        # Count destroyed bricks
        destroyed_count = sum(1 for brick in bricks if brick.is_destroyed())
        
        # Only update if there's a change
        if destroyed_count > self._bricks_destroyed:
            # Calculate points based on number of bricks destroyed
            # Each brick destroyed gives 100 points
            points_earned = (destroyed_count - self._bricks_destroyed) * 100
            self._score += points_earned
            self._bricks_destroyed = destroyed_count
            
            # Update max bricks if needed
            if self._max_bricks < len(bricks):
                self._max_bricks = len(bricks)

    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            Current score value
        """
        return self._score

    def get_lives(self) -> int:
        """
        Get the remaining lives.
        
        Returns:
            Number of remaining lives
        """
        return self._lives

    def lose_life(self) -> None:
        """
        Decrease the number of lives by one.
        """
        self._lives -= 1

    def is_win(self, bricks: List['Brick']) -> bool:
        """
        Check if the player has won the game.
        
        A win occurs when all bricks have been destroyed.
        
        Args:
            bricks: List of all bricks in the game
            
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return len(bricks) > 0 and all(brick.is_destroyed() for brick in bricks)

    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.
        
        A loss occurs when all lives are exhausted.
        
        Returns:
            True if no lives remain, False otherwise
        """
        return self._lives <= 0

    def reset(self) -> None:
        """
        Reset the score and lives to initial values.
        """
        self._score = 0
        self._bricks_destroyed = 0
        self._lives = 3