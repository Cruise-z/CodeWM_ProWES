"""
Score module for the Brick Breaker game.

This module defines the Score class which handles scoring logic,
including updating scores when bricks are destroyed and determining
win/lose conditions.
"""

from typing import Optional
from brick_breaker.brick import Brick


class Score:
    """
    Represents the score in the Brick Breaker game.
    
    Tracks the player's score and provides methods for updating it
    based on game events like brick destruction.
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
            Current score as an integer
        """
        return self._value

    def update(self, brick: Brick) -> None:
        """
        Update the score based on a destroyed brick.
        
        Args:
            brick: The brick that was destroyed
        """
        # Simple scoring system: each brick gives 10 points
        self._value += 10

    def reset(self) -> None:
        """
        Reset the score to zero.
        """
        self._value = 0

    def is_win_condition(self, bricks: list) -> bool:
        """
        Check if all bricks have been destroyed (win condition).
        
        Args:
            bricks: List of all bricks in the game
            
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return all(brick.destroyed for brick in bricks)

    def is_lose_condition(self, ball_y: float, screen_height: int) -> bool:
        """
        Check if the ball has fallen below the screen (lose condition).
        
        Args:
            ball_y: Current y-coordinate of the ball
            screen_height: Height of the game screen
            
        Returns:
            True if ball has fallen below screen, False otherwise
        """
        return ball_y > screen_height