"""Score management and win/loss conditions for the brick breaker game."""

from typing import Optional


class Score:
    """Manages the score and win/loss conditions in the brick breaker game.
    
    Attributes:
        value (int): The current score.
    """

    def __init__(self, initial_value: int = 0):
        """Initialize the score manager.
        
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

    def is_winner(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """Check if the player has won the game.
        
        Args:
            bricks_destroyed (int): The number of bricks destroyed.
            total_bricks (int): The total number of bricks in the game.
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise.
        """
        return bricks_destroyed >= total_bricks

    def is_game_over(self, lives: int) -> bool:
        """Check if the game is over due to lack of lives.
        
        Args:
            lives (int): The number of remaining lives.
            
        Returns:
            bool: True if no lives remain, False otherwise.
        """
        return lives <= 0