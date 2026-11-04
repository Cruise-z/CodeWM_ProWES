"""
Score tracking and win/loss conditions for the brick breaker game.

This module defines the Score class which manages the player's score
and determines game end conditions.
"""

from typing import Union


class Score:
    """
    Tracks the player's score and manages game end conditions.
    
    The score increases when bricks are destroyed and affects game win/loss states.
    """

    def __init__(self, initial_points: int = 0) -> None:
        """
        Initialize the score tracker with optional initial points.
        
        Args:
            initial_points: Starting score value
        """
        self.points = initial_points

    def update(self, points: Union[int, float]) -> None:
        """
        Update the score by adding points.
        
        Args:
            points: Points to add to the current score
        """
        self.points += points

    def is_win(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """
        Check if the player has won the game.
        
        Args:
            bricks_destroyed: Number of bricks already destroyed
            total_bricks: Total number of bricks in the game
            
        Returns:
            True if all bricks have been destroyed, False otherwise
        """
        return bricks_destroyed >= total_bricks

    def is_loss(self, balls_lost: int, max_balls: int) -> bool:
        """
        Check if the player has lost the game.
        
        Args:
            balls_lost: Number of balls that have been lost
            max_balls: Maximum allowed balls before game over
            
        Returns:
            True if maximum balls have been lost, False otherwise
        """
        return balls_lost >= max_balls