"""
Score tracking and game rules for the Brick Breaker game.

This module defines the Score class which handles the player's score
and implements win/loss conditions based on game progress.
"""

from typing import Optional


class Score:
    """
    Represents the score in the Brick Breaker game.
    
    The score tracks points earned by destroying bricks and determines
    game win/loss conditions.
    """

    def __init__(self, initial_value: int = 0) -> None:
        """
        Initialize a new Score instance.
        
        Args:
            initial_value: Initial score value (default: 0)
        """
        self._value = initial_value
        
    @property
    def value(self) -> int:
        """
        Get the current score value.
        
        Returns:
            The current score
        """
        return self._value
        
    def update(self, points: int) -> None:
        """
        Update the score by adding points.
        
        Args:
            points: Points to add to the current score
        """
        self._value += points
        
    def reset(self) -> None:
        """
        Reset the score to zero.
        """
        self._value = 0
        
    def is_win(self, bricks: list) -> bool:
        """
        Check if the player has won the game.
        
        A player wins when all bricks have been destroyed.
        
        Args:
            bricks: List of brick objects in the game
            
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return all(not brick.alive for brick in bricks)
        
    def is_loss(self, ball_y: float, screen_height: int) -> bool:
        """
        Check if the player has lost the game.
        
        A player loses when the ball falls below the screen.
        
        Args:
            ball_y: Current y-coordinate of the ball
            screen_height: Height of the game screen
            
        Returns:
            True if the ball has fallen below the screen, False otherwise
        """
        return ball_y > screen_height