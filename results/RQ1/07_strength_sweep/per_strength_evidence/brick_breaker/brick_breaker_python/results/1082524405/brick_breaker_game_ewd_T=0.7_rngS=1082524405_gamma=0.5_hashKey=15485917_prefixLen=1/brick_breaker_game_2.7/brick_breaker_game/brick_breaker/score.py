"""Score tracking logic for the brick breaker game."""

class Score:
    """Tracks the player's score in the brick breaker game."""

    def __init__(self) -> None:
        """Initialize the score to zero."""
        self._value: int = 0

    @property
    def value(self) -> int:
        """Get the current score value.
        
        Returns:
            The current score.
        """
        return self._value

    def update(self, points: int) -> None:
        """Update the score by adding the specified points.
        
        Args:
            points: The number of points to add to the score.
        """
        self._value += points

    def reset(self) -> None:
        """Reset the score to zero."""
        self._value = 0