"""Score tracking and game outcome logic for the brick breaker game."""

class Score:
    """Tracks the player's score and determines game outcomes.
    
    Attributes:
        value (int): The current score of the player.
    """

    def __init__(self) -> None:
        """Initialize a new score tracker with zero points."""
        self.value = 0

    def update(self, points: int) -> None:
        """Add points to the current score.
        
        Args:
            points (int): The number of points to add to the score.
        """
        self.value += points

    def get_value(self) -> int:
        """Get the current score.
        
        Returns:
            int: The current score value.
        """
        return self.value

    def is_win(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """Determine if the player has won the game.
        
        Args:
            bricks_destroyed (int): The number of bricks that have been destroyed.
            total_bricks (int): The total number of bricks in the game.
            
        Returns:
            bool: True if all bricks have been destroyed, False otherwise.
        """
        return bricks_destroyed >= total_bricks

    def is_loss(self, bricks_remaining: int) -> bool:
        """Determine if the player has lost the game.
        
        Args:
            bricks_remaining (int): The number of bricks remaining in the game.
            
        Returns:
            bool: True if no bricks remain, False otherwise.
        """
        return bricks_remaining <= 0