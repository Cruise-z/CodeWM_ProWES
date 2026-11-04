"""
Score tracking and game end conditions for the Brick Breaker game.

This module defines the Score class which manages the player's score
and determines win/loss conditions.
"""

from typing import Optional


class Score:
    """
    Tracks the player's score and game state in the Brick Breaker game.
    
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
        self._game_over = False
        self._win = False

    @property
    def value(self) -> int:
        """
        Get the current score value.
        
        Returns:
            The current score
        """
        return self._value

    @property
    def game_over(self) -> bool:
        """
        Check if the game has ended.
        
        Returns:
            True if the game is over, False otherwise
        """
        return self._game_over

    @property
    def win(self) -> bool:
        """
        Check if the player has won.
        
        Returns:
            True if the player has won, False otherwise
        """
        return self._win

    def update(self, points: int) -> None:
        """
        Update the score by adding points.
        
        Args:
            points: Points to add to the score
        """
        self._value += points

    def set_win(self) -> None:
        """
        Set the game state to winning.
        
        This method should be called when all bricks have been destroyed.
        """
        self._win = True
        self._game_over = True

    def set_loss(self) -> None:
        """
        Set the game state to losing.
        
        This method should be called when the ball falls below the paddle.
        """
        self._game_over = True