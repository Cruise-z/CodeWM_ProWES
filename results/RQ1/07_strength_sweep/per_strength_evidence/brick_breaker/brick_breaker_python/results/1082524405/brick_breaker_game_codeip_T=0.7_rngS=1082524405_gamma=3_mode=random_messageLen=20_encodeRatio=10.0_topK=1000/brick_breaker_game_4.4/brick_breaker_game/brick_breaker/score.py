"""Score tracking and win/loss conditions for the Brick Breaker game."""

from typing import List
from brick_breaker.brick import Brick


class Score:
    """Tracks the player's score and determines win/loss conditions.
    
    Attributes:
        points (int): The current score.
        bricks_destroyed (int): The number of bricks destroyed.
        total_bricks (int): The total number of bricks in the game.
    """

    def __init__(self, bricks: List[Brick]) -> None:
        """Initialize the score tracker.
        
        Args:
            bricks (List[Brick]): The list of bricks in the game.
        """
        self.points = 0
        self.bricks_destroyed = 0
        self.total_bricks = len(bricks)

    def update(self, brick: Brick) -> None:
        """Update the score when a brick is destroyed.
        
        Args:
            brick (Brick): The brick that was destroyed.
        """
        if not brick.destroyed:
            brick.destroy()
            self.bricks_destroyed += 1
            self.points += 10

    def is_win(self) -> bool:
        """Check if the player has won the game.
        
        Returns:
            bool: True if all bricks are destroyed, False otherwise.
        """
        return self.bricks_destroyed >= self.total_bricks

    def is_loss(self) -> bool:
        """Check if the player has lost the game.
        
        Returns:
            bool: Always returns False for this implementation.
                  In a full game, this might check if the ball is lost.
        """
        # In a more complete implementation, this would check if the ball is lost
        # For now, we assume the game continues until all bricks are destroyed
        return False