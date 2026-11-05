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
        """Update the score by adding the specified points.
        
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

    def is_winner(self, total_bricks: int) -> bool:
        """Check if the player has won by destroying all bricks.
        
        Args:
            total_bricks (int): The total number of bricks in the game.
            
        Returns:
            bool: True if all bricks have been destroyed, False otherwise.
        """
        # This is a simplified implementation assuming we track destroyed bricks
        # In a full implementation, we might need a separate counter or 
        # check brick states directly
        return self.value >= total_bricks * 10  # Assume 10 points per brick

    def is_game_over(self, lives: int) -> bool:
        """Check if the game is over due to lack of lives.
        
        Args:
            lives (int): The number of lives remaining.
            
        Returns:
            bool: True if no lives remain, False otherwise.
        """
        return lives <= 0