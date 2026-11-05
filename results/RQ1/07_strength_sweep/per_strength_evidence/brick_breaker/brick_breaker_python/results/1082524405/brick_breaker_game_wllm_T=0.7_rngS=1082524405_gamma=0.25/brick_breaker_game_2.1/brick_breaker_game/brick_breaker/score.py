"""
Score tracking and game rules for the Brick Breaker game.

This module defines the Score class which handles the player's score
and determines win/lose conditions based on the game state.
"""

class Score:
    """
    Represents the score in the Brick Breaker game.
    
    The score tracks the player's points and determines whether the player
    has won or lost the game based on the number of bricks destroyed.
    """

    def __init__(self) -> None:
        """Initialize a new Score instance."""
        self._value = 0
        
    @property
    def value(self) -> int:
        """
        Get the current score value.
        
        Returns:
            The current score
        """
        return self._value
        
    def update(self, points: int) -> None:
        """
        Update the score by adding points.
        
        Args:
            points: Points to add to the current score
        """
        self._value += points
        
    def is_win(self, total_bricks: int, destroyed_bricks: int) -> bool:
        """
        Check if the player has won the game.
        
        A player wins when all bricks have been destroyed.
        
        Args:
            total_bricks: Total number of bricks in the game
            destroyed_bricks: Number of bricks that have been destroyed
            
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return destroyed_bricks >= total_bricks
        
    def is_lose(self, ball_y: float, screen_height: float) -> bool:
        """
        Check if the player has lost the game.
        
        A player loses when the ball falls below the screen.
        
        Args:
            ball_y: Current y-coordinate of the ball
            screen_height: Height of the game screen
            
        Returns:
            True if the ball has fallen below the screen, False otherwise
        """
        return ball_y > screen_height