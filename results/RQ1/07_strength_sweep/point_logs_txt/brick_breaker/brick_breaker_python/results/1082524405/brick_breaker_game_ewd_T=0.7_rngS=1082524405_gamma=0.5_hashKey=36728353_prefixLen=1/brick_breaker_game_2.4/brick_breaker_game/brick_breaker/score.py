"""Score tracking and win/loss conditions for the brick breaker game."""

from typing import List
from brick_breaker.brick import Brick


class Score:
    """Tracks the player's score and determines game win/loss conditions.
    
    Attributes:
        points (int): The current score.
        bricks_destroyed (int): The number of bricks destroyed.
        total_bricks (int): The total number of bricks in the game.
    """

    def __init__(self, bricks: List[Brick]):
        """Initialize the score tracker.
        
        Args:
            bricks (List[Brick]): The list of bricks in the game.
        """
        self.points = 0
        self.bricks_destroyed = 0
        self.total_bricks = len(bricks)

    def update(self, bricks: List[Brick]) -> None:
        """Update the score based on destroyed bricks.
        
        Args:
            bricks (List[Brick]): The list of bricks in the game.
        """
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        if destroyed_count > self.bricks_destroyed:
            # Award points for each brick destroyed
            self.points += (destroyed_count - self.bricks_destroyed) * 10
            self.bricks_destroyed = destroyed_count

    def is_win(self) -> bool:
        """Check if all bricks have been destroyed.
        
        Returns:
            bool: True if all bricks are destroyed, False otherwise.
        """
        return self.bricks_destroyed >= self.total_bricks

    def is_loss(self) -> bool:
        """Check if the game is lost (ball missed).
        
        Note: This implementation assumes the game logic handles ball loss
        through other means (e.g., ball going below paddle).
        This method is included for completeness and future expansion.
        
        Returns:
            bool: Always returns False in this basic implementation.
        """
        # In a more complex implementation, this might check if the ball
        # has gone below the paddle or lives have been exhausted
        return False