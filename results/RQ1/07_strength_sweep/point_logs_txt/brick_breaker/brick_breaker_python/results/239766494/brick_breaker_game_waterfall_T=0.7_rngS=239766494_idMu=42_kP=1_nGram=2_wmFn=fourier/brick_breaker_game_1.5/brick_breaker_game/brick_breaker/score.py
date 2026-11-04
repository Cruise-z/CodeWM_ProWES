"""Score tracking and win/loss conditions for the brick breaker game."""

from typing import Optional


class Score:
    """Tracks the player's score and determines game win/loss conditions.
    
    Attributes:
        points: Current score points.
        bricks_destroyed: Number of bricks destroyed.
        bricks_to_win: Total number of bricks needed to win.
    """

    def __init__(self, bricks_to_win: int = 0):
        """Initialize the score tracker.
        
        Args:
            bricks_to_win: Total number of bricks in the game (default: 0).
        """
        self.points: int = 0
        self.bricks_destroyed: int = 0
        self.bricks_to_win: int = bricks_to_win

    def update(self, bricks_destroyed: int = 0, points: int = 0) -> None:
        """Update the score with new points and brick destructions.
        
        Args:
            bricks_destroyed: Number of bricks destroyed in this update (default: 0).
            points: Points to add to the score (default: 0).
        """
        self.bricks_destroyed += bricks_destroyed
        self.points += points

    def is_winner(self) -> bool:
        """Check if the player has won the game.
        
        Returns:
            True if all bricks have been destroyed, False otherwise.
        """
        return self.bricks_to_win > 0 and self.bricks_destroyed >= self.bricks_to_win

    def is_loser(self) -> bool:
        """Check if the player has lost the game.
        
        Note: In this simplified version, there's no lose condition based on lives.
        This method always returns False unless additional logic is added.
        
        Returns:
            False in this implementation.
        """
        # For now, there's no lose condition
        # In a more complex implementation, this might check remaining lives
        return False