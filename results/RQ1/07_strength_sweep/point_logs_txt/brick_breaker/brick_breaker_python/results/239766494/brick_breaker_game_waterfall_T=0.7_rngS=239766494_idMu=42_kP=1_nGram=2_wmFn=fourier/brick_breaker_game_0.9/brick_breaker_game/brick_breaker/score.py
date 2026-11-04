"""Score tracking and win/loss conditions for the brick breaker game."""

class Score:
    """Tracks the player's score in the brick breaker game."""

    def __init__(self) -> None:
        """Initialize the score to zero."""
        self._value = 0

    @property
    def value(self) -> int:
        """Get the current score.
        
        Returns:
            The current score value.
        """
        return self._value

    def update(self, points: int) -> None:
        """Update the score by adding points.
        
        Args:
            points: The number of points to add to the score.
        """
        self._value += points

    def reset(self) -> None:
        """Reset the score to zero."""
        self._value = 0

    def is_win(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """Check if the player has won the game.
        
        Args:
            bricks_destroyed: Number of bricks destroyed so far.
            total_bricks: Total number of bricks in the game.
            
        Returns:
            True if all bricks have been destroyed, False otherwise.
        """
        return bricks_destroyed >= total_bricks

    def is_loss(self, lives: int) -> bool:
        """Check if the player has lost the game.
        
        Args:
            lives: Number of remaining lives.
            
        Returns:
            True if no lives remain, False otherwise.
        """
        return lives <= 0