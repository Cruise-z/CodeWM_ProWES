"""
Score tracking and win/loss conditions for the brick breaker game.

This module defines the Score class which manages the player's score
and determines game win/loss conditions.
"""

from typing import Optional


class Score:
    """
    Represents the score tracking system for the brick breaker game.
    
    This class keeps track of the player's current score and provides
    methods to update the score and check game end conditions.
    """

    def __init__(self, initial_points: int = 0):
        """
        Initialize a new Score instance.
        
        Args:
            initial_points: Starting score value (default: 0)
        """
        self._points: int = initial_points

    @property
    def points(self) -> int:
        """
        Get the current score.
        
        Returns:
            The current score as an integer
        """
        return self._points

    def update(self, points: int) -> None:
        """
        Update the score by adding the specified points.
        
        Args:
            points: Points to add to the current score
        """
        self._points += points

    def is_game_over(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """
        Determine if the game is over based on brick destruction.
        
        Args:
            bricks_destroyed: Number of bricks already destroyed
            total_bricks: Total number of bricks in the game
            
        Returns:
            True if all bricks have been destroyed, False otherwise
        """
        return bricks_destroyed >= total_bricks

    def get_win_message(self, bricks_destroyed: int, total_bricks: int) -> Optional[str]:
        """
        Get a win message if the game has been won.
        
        Args:
            bricks_destroyed: Number of bricks already destroyed
            total_bricks: Total number of bricks in the game
            
        Returns:
            A win message string if the game is won, None otherwise
        """
        if self.is_game_over(bricks_destroyed, total_bricks):
            return f"Congratulations! You cleared all bricks with {self._points} points!"
        return None