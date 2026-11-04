"""
Score module for the Brick Breaker game.

This module defines the Score class which handles scoring logic,
including updating scores when bricks are destroyed and determining
win/lose conditions.
"""

from typing import Optional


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

    def update(self, destroyed_brick: Optional['Brick'] = None) -> None:
        """
        Update the score based on game events.
        
        Args:
            destroyed_brick: The brick that was destroyed (optional)
        """
        # For now, we'll simply increment the score by 10 points per brick
        # In a more complex implementation, this could vary by brick type
        self._value += 10

    def reset(self) -> None:
        """
        Reset the score to its initial value.
        """
        self._value = 0

    def is_win_condition(self, total_bricks: int, destroyed_bricks: int) -> bool:
        """
        Check if the win condition has been met.
        
        Args:
            total_bricks: Total number of bricks in the level
            destroyed_bricks: Number of bricks already destroyed
            
        Returns:
            True if all bricks have been destroyed, False otherwise
        """
        return destroyed_bricks >= total_bricks

    def is_lose_condition(self, ball_lost: bool) -> bool:
        """
        Check if the lose condition has been met.
        
        Args:
            ball_lost: Whether the ball has been lost (fallen below paddle)
            
        Returns:
            True if the ball has been lost, False otherwise
        """
        return ball_lost