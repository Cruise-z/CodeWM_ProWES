"""
Score tracking and game end conditions for the Brick Breaker game.

This module defines the Score class which handles scoring logic
and determines win/loss conditions based on brick destruction.
"""

from typing import Optional


class Score:
    """
    Represents the current score and game state in the Brick Breaker game.
    
    This class tracks the player's score and determines when the game
    has been won or lost based on brick destruction.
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
    
    def is_win(self, total_bricks: int, destroyed_bricks: int) -> bool:
        """
        Check if the player has won the game.
        
        A player wins when all bricks have been destroyed.
        
        Args:
            total_bricks: Total number of bricks in the game
            destroyed_bricks: Number of bricks that have been destroyed
            
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return destroyed_bricks >= total_bricks
    
    def is_loss(self, ball_y: float, screen_height: float) -> bool:
        """
        Check if the player has lost the game.
        
        A player loses when the ball falls below the screen.
        
        Args:
            ball_y: Current y-coordinate of the ball
            screen_height: Height of the game screen
            
        Returns:
            True if ball has fallen below screen, False otherwise
        """
        return ball_y > screen_height