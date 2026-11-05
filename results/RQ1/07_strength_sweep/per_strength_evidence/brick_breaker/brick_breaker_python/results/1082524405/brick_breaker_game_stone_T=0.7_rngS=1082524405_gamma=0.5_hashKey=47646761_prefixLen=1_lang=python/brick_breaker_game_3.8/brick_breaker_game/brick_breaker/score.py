"""
Score management for the Brick Breaker game.

This module contains the Score class which handles tracking and updating
the player's score throughout the game.
"""

class Score:
    """
    Represents the player's score in the Brick Breaker game.
    
    The score is updated when bricks are destroyed and can be retrieved
    to display to the player.
    """

    def __init__(self, initial_value: int = 0):
        """
        Initialize the Score with an optional initial value.
        
        Args:
            initial_value: Starting score value (default: 0)
        """
        self._value = initial_value

    @property
    def value(self) -> int:
        """
        Get the current score value.
        
        Returns:
            int: The current score
        """
        return self._value

    def update(self, points: int) -> None:
        """
        Update the score by adding the specified points.
        
        Args:
            points: Number of points to add to the score
        """
        self._value += points

    def reset(self) -> None:
        """
        Reset the score to zero.
        """
        self._value = 0