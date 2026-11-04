"""Score tracking and win/loss conditions for the brick breaker game."""

from typing import List


class Score:
    """Tracks the player's score and determines game win/loss conditions.
    
    Attributes:
        points (int): The current score.
        bricks_destroyed (int): The number of bricks destroyed.
        total_bricks (int): The total number of bricks in the game.
    """

    def __init__(self, total_bricks: int = 0):
        """Initialize the score tracker.
        
        Args:
            total_bricks (int): The total number of bricks in the game. Defaults to 0.
        """
        self.points = 0
        self.bricks_destroyed = 0
        self.total_bricks = total_bricks

    def update(self, bricks_destroyed: int = 1) -> None:
        """Update the score when bricks are destroyed.
        
        Args:
            bricks_destroyed (int): The number of bricks destroyed at once. Defaults to 1.
        """
        self.bricks_destroyed += bricks_destroyed
        # Each brick destroyed gives 10 points
        self.points += bricks_destroyed * 10

    def get_score(self) -> int:
        """Get the current score.
        
        Returns:
            int: The current score.
        """
        return self.points

    def get_bricks_destroyed(self) -> int:
        """Get the number of bricks destroyed.
        
        Returns:
            int: The number of bricks destroyed.
        """
        return self.bricks_destroyed

    def is_winner(self) -> bool:
        """Check if the player has won the game.
        
        Returns:
            bool: True if all bricks have been destroyed, False otherwise.
        """
        return self.bricks_destroyed >= self.total_bricks

    def is_game_over(self, lives: int) -> bool:
        """Check if the game is over (no lives remaining).
        
        Args:
            lives (int): The number of lives remaining.
            
        Returns:
            bool: True if the game is over, False otherwise.
        """
        return lives <= 0

    def reset(self) -> None:
        """Reset the score to initial values."""
        self.points = 0
        self.bricks_destroyed = 0