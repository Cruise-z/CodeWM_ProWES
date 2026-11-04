"""Score tracking and win/loss rules for the Brick Breaker game."""

class Score:
    """Tracks the player's score in the Brick Breaker game.
    
    Attributes:
        value (int): The current score of the player.
    """

    def __init__(self) -> None:
        """Initialize a new Score instance with zero points."""
        self.value = 0

    def update(self, points: int) -> None:
        """Update the score by adding the specified number of points.
        
        Args:
            points (int): The number of points to add to the score.
                          Can be positive or negative.
        """
        self.value += points

    def get_value(self) -> int:
        """Get the current score value.
        
        Returns:
            int: The current score.
        """
        return self.value