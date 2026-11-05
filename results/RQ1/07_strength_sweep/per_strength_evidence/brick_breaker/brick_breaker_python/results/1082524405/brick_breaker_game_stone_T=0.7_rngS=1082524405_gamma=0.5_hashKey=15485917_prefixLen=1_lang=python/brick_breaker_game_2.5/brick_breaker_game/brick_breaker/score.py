"""
Score tracking for the brick breaker game.

This module defines the Score class which handles scoring logic,
including updating points and determining win/loss conditions.
"""

class Score:
    """
    Represents the score in the brick breaker game.
    
    The score tracks the player's points and provides methods to update
    the score and check game end conditions.
    """

    def __init__(self, initial_points: int = 0):
        """
        Initialize a new Score instance.
        
        Args:
            initial_points: The initial score value (default: 0).
        """
        self._points = initial_points

    @property
    def points(self) -> int:
        """
        Get the current score.
        
        Returns:
            The current point value.
        """
        return self._points

    def update(self, points: int) -> None:
        """
        Update the score by adding points.
        
        Args:
            points: The number of points to add to the score.
        """
        self._points += points

    def is_game_over(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """
        Determine if the game is over based on brick destruction.
        
        Args:
            bricks_destroyed: The number of bricks that have been destroyed.
            total_bricks: The total number of bricks in the game.
            
        Returns:
            True if all bricks have been destroyed, False otherwise.
        """
        return bricks_destroyed >= total_bricks

    def is_win(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """
        Determine if the player has won the game.
        
        Args:
            bricks_destroyed: The number of bricks that have been destroyed.
            total_bricks: The total number of bricks in the game.
            
        Returns:
            True if all bricks have been destroyed, False otherwise.
        """
        return self.is_game_over(bricks_destroyed, total_bricks)