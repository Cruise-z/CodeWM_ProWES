"""
Score management for the Brick Breaker game.

This module defines the Score class which handles tracking and updating
the player's score throughout the game.
"""

class Score:
    """
    Represents the score in the Brick Breaker game.
    
    The score tracks the player's progress and can be updated when bricks
    are destroyed.
    """

    def __init__(self, initial_value: int = 0):
        """
        Initialize the Score with an initial value.
        
        Args:
            initial_value (int): Starting score value (default: 0).
        """
        self._value = initial_value

    @property
    def value(self) -> int:
        """
        Get the current score value.
        
        Returns:
            int: The current score.
        """
        return self._value

    def update(self, points: int) -> None:
        """
        Update the score by adding points.
        
        Args:
            points (int): Points to add to the current score.
        """
        self._value += points

    def reset(self) -> None:
        """
        Reset the score to zero.
        """
        self._value = 0