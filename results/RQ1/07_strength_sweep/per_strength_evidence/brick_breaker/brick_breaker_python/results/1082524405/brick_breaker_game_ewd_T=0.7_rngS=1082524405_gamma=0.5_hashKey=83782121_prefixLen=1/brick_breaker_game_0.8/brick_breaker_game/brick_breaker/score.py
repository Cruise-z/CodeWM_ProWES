"""
Score tracking and game end conditions for the Brick Breaker game.

This module defines the Score class which manages the player's score
and determines when the game is won or lost.
"""

from typing import Optional


class Score:
    """
    Tracks the player's score and game end conditions.
    
    The score increases when bricks are destroyed. The game ends when
    all bricks are destroyed (win) or when the ball falls below the paddle (lose).
    """

    def __init__(self, initial_value: int = 0) -> None:
        """
        Initialize a new Score instance.
        
        Args:
            initial_value: Starting score value (default: 0)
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

    def update(self, points: int) -> None:
        """
        Update the score by adding the specified number of points.
        
        Args:
            points: Number of points to add to the score
        """
        self._value += points

    def is_win(self, total_bricks: int, destroyed_bricks: int) -> bool:
        """
        Check if the player has won the game.
        
        The player wins when all bricks are destroyed.
        
        Args:
            total_bricks: Total number of bricks in the game
            destroyed_bricks: Number of bricks that have been destroyed
            
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return destroyed_bricks >= total_bricks

    def is_loss(self, ball_y: float, paddle_y: float) -> bool:
        """
        Check if the player has lost the game.
        
        The player loses when the ball falls below the paddle.
        
        Args:
            ball_y: Current y-coordinate of the ball
            paddle_y: Current y-coordinate of the paddle
            
        Returns:
            True if the ball has fallen below the paddle, False otherwise
        """
        return ball_y > paddle_y