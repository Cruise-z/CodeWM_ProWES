"""
Score tracking and game end conditions for the Brick Breaker game.

This module provides the Score class which handles scoring logic
and determines win/loss conditions based on game progress.
"""

class Score:
    """
    Tracks the player's score and game state in the Brick Breaker game.
    
    The score increases when bricks are destroyed and can determine
    whether the player has won or lost the game.
    """

    def __init__(self) -> None:
        """Initialize a new Score instance with zero points."""
        self.points: int = 0

    def update(self, points: int) -> None:
        """
        Update the player's score by adding the specified points.
        
        Args:
            points: Number of points to add to the current score
        """
        self.points += points

    def get_points(self) -> int:
        """
        Get the current score.
        
        Returns:
            The current points scored by the player
        """
        return self.points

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

    def is_loss(self, ball_y: float, screen_height: float) -> bool:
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