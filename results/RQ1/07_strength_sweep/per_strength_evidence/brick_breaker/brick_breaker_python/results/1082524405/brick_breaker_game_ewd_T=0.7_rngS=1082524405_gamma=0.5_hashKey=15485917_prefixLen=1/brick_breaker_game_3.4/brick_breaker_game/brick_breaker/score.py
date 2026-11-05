"""
Score tracking and win/loss conditions for the brick breaker game.

This module defines the Score class which manages the player's score
and determines game end conditions.
"""

from typing import Optional


class Score:
    """
    Represents the score in the brick breaker game.
    
    This class tracks the player's points and determines when the game
    should end based on winning or losing conditions.
    """

    def __init__(self, initial_points: int = 0) -> None:
        """
        Initialize a new Score instance.
        
        Args:
            initial_points: Starting score value (default: 0)
        """
        self._points = initial_points

    @property
    def points(self) -> int:
        """
        Get the current score.
        
        Returns:
            The current score value
        """
        return self._points

    def update(self, points: int) -> None:
        """
        Update the score by adding points.
        
        Args:
            points: Points to add to the current score
        """
        self._points += points

    def is_game_over(self, bricks_destroyed: int, total_bricks: int, lives: int) -> bool:
        """
        Determine if the game is over based on win/lose conditions.
        
        Args:
            bricks_destroyed: Number of bricks already destroyed
            total_bricks: Total number of bricks in the game
            lives: Current number of lives remaining
            
        Returns:
            True if game is over (win or lose), False otherwise
        """
        # Win condition: all bricks destroyed
        if bricks_destroyed >= total_bricks:
            return True
            
        # Lose condition: no lives remaining
        if lives <= 0:
            return True
            
        return False

    def is_win(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """
        Determine if the player has won the game.
        
        Args:
            bricks_destroyed: Number of bricks already destroyed
            total_bricks: Total number of bricks in the game
            
        Returns:
            True if player has won, False otherwise
        """
        return bricks_destroyed >= total_bricks

    def is_loss(self, lives: int) -> bool:
        """
        Determine if the player has lost the game.
        
        Args:
            lives: Current number of lives remaining
            
        Returns:
            True if player has lost, False otherwise
        """
        return lives <= 0