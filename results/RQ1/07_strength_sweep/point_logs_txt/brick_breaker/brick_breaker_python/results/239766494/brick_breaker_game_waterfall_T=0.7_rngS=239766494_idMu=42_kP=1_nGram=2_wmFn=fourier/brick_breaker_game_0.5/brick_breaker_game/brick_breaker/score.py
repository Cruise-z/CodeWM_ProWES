"""Score tracking and game outcome logic for the brick breaker game."""

from typing import Optional


class Score:
    """Tracks the player's score and determines game outcomes.
    
    Attributes:
        value (int): The current score of the player.
    """

    def __init__(self, initial_value: int = 0):
        """Initialize the score tracker.
        
        Args:
            initial_value (int): The initial score value. Defaults to 0.
        """
        self.value = initial_value

    def update(self, points: int) -> None:
        """Update the score by adding points.
        
        Args:
            points (int): The number of points to add to the score.
        """
        self.value += points

    def get_value(self) -> int:
        """Get the current score.
        
        Returns:
            int: The current score value.
        """
        return self.value

    def reset(self) -> None:
        """Reset the score to zero."""
        self.value = 0

    def is_win(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """Determine if the player has won the game.
        
        Args:
            bricks_destroyed (int): The number of bricks that have been destroyed.
            total_bricks (int): The total number of bricks in the game.
            
        Returns:
            bool: True if all bricks have been destroyed, False otherwise.
        """
        return bricks_destroyed >= total_bricks

    def is_loss(self, lives: int) -> bool:
        """Determine if the player has lost the game.
        
        Args:
            lives (int): The number of lives remaining.
            
        Returns:
            bool: True if the player has no lives remaining, False otherwise.
        """
        return lives <= 0