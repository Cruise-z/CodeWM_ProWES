"""Score tracking and win/loss conditions for the brick breaker game."""

from typing import Optional


class Score:
    """Tracks the player's score and determines game end conditions.
    
    Attributes:
        points: Current score points.
        bricks_destroyed: Number of bricks destroyed.
        bricks_to_destroy: Total number of bricks in the game.
        game_over: Flag indicating if the game has ended.
        won: Flag indicating if the player has won.
    """

    def __init__(self, total_bricks: int = 0):
        """Initialize the score tracker.
        
        Args:
            total_bricks: Total number of bricks in the game (default: 0).
        """
        self.points: int = 0
        self.bricks_destroyed: int = 0
        self.bricks_to_destroy: int = total_bricks
        self.game_over: bool = False
        self.won: bool = False

    def update(self, bricks_destroyed: int = 0, points: int = 0) -> None:
        """Update the score with new points and brick destruction.
        
        Args:
            bricks_destroyed: Number of bricks destroyed in the last event (default: 0).
            points: Points earned in the last event (default: 0).
        """
        self.bricks_destroyed += bricks_destroyed
        self.points += points
        
        # Check win condition
        if self.bricks_destroyed >= self.bricks_to_destroy and self.bricks_to_destroy > 0:
            self.won = True
            self.game_over = True

    def lose(self) -> None:
        """Set the game over flag to indicate player loss."""
        self.game_over = True
        self.won = False

    def reset(self, total_bricks: int = 0) -> None:
        """Reset the score to initial state.
        
        Args:
            total_bricks: Total number of bricks in the new game (default: 0).
        """
        self.points = 0
        self.bricks_destroyed = 0
        self.bricks_to_destroy = total_bricks
        self.game_over = False
        self.won = False