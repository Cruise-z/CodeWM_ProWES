"""Score tracking and win/loss rules for the brick breaker game."""

class Score:
    """Tracks the player's score in the brick breaker game."""

    def __init__(self) -> None:
        """Initialize the score to zero."""
        self.value = 0

    def update(self, points: int) -> None:
        """Update the score by adding points.
        
        Args:
            points: The number of points to add to the score.
        """
        self.value += points