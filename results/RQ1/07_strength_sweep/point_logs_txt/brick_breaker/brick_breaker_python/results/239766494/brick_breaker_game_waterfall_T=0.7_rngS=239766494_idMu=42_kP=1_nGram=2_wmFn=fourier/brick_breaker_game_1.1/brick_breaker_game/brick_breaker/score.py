"""Score tracking and win/loss rules for the brick breaker game."""

import pygame


class Score:
    """Tracks the player's score in the brick breaker game."""

    def __init__(self) -> None:
        """Initialize the score to zero."""
        self.value = 0

    def update(self, points: int) -> None:
        """Update the score by adding points.
        
        Args:
            points: Number of points to add to the current score.
        """
        self.value += points

    def get_value(self) -> int:
        """Get the current score value.
        
        Returns:
            The current score value.
        """
        return self.value

    def is_win(self, total_bricks: int) -> bool:
        """Check if the player has won by destroying all bricks.
        
        Args:
            total_bricks: Total number of bricks in the game.
            
        Returns:
            True if all bricks have been destroyed, False otherwise.
        """
        # This is a simplified win condition
        # In a real implementation, we would track destroyed bricks
        # For now, we'll assume the score reflects the number of destroyed bricks
        return self.value >= total_bricks * 10  # Assuming 10 points per brick

    def is_loss(self) -> bool:
        """Check if the player has lost (e.g., ball falls below paddle).
        
        Returns:
            True if the player has lost, False otherwise.
        """
        # This is a placeholder for loss conditions
        # In a real implementation, this might check if the ball has fallen below the paddle
        return False