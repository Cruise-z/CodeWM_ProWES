"""Score management and win/loss rules for the brick breaker game."""

from typing import Optional


class Score:
    """Manages the score and determines game win/loss conditions.
    
    Attributes:
        points (int): The current score.
        bricks_destroyed (int): The number of bricks destroyed.
        total_bricks (int): The total number of bricks in the game.
    """

    def __init__(self, initial_score: int = 0, total_bricks: int = 0):
        """Initialize the score manager.
        
        Args:
            initial_score (int): The initial score. Defaults to 0.
            total_bricks (int): The total number of bricks in the game. Defaults to 0.
        """
        self.points = initial_score
        self.bricks_destroyed = 0
        self.total_bricks = total_bricks

    def update(self, points: int) -> None:
        """Update the score by adding points.
        
        Args:
            points (int): The points to add to the current score.
        """
        self.points += points

    def increment_bricks_destroyed(self) -> None:
        """Increment the count of destroyed bricks."""
        self.bricks_destroyed += 1

    def get_score(self) -> int:
        """Get the current score.
        
        Returns:
            int: The current score.
        """
        return self.points

    def is_game_won(self) -> bool:
        """Check if the game has been won.
        
        Returns:
            bool: True if all bricks have been destroyed, False otherwise.
        """
        return self.total_bricks > 0 and self.bricks_destroyed >= self.total_bricks

    def set_total_bricks(self, total: int) -> None:
        """Set the total number of bricks in the game.
        
        Args:
            total (int): The total number of bricks.
        """
        self.total_bricks = total