"""
Score tracking and game end conditions for the Brick Breaker game.

This module defines the Score class which handles scoring logic
and determines win/loss conditions based on game progress.
"""

class Score:
    """
    Tracks the player's score and game state in the Brick Breaker game.
    
    The score increases when bricks are destroyed and the game ends
    when all bricks are cleared or the ball falls below the paddle.
    """

    def __init__(self) -> None:
        """Initialize a new Score instance with zero score."""
        self._value: int = 0

    @property
    def value(self) -> int:
        """
        Get the current score value.
        
        Returns:
            The current score as an integer
        """
        return self._value

    def update(self, points: int) -> None:
        """
        Update the score by adding points.
        
        Args:
            points: Number of points to add to the current score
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

    def is_loss(self, ball_y: float, paddle_y: float) -> bool:
        """
        Check if the player has lost the game.
        
        A player loses when the ball falls below the paddle.
        
        Args:
            ball_y: Current y-coordinate of the ball
            paddle_y: Current y-coordinate of the paddle
            
        Returns:
            True if the ball has fallen below the paddle, False otherwise
        """
        return ball_y > paddle_y