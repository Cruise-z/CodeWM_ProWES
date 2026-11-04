"""
Score tracking and game rules for the brick breaker game.

This module defines the Score class which handles score updates,
win conditions, and loss conditions.
"""

class Score:
    """
    Represents the score in the brick breaker game.
    
    The score tracks the player's points and determines when the game is won.
    """

    def __init__(self) -> None:
        """Initialize a new score tracker."""
        self.value = 0

    def update(self, points: int) -> None:
        """
        Update the score by adding points.
        
        Args:
            points: The number of points to add to the current score
        """
        self.value += points

    def is_win(self, total_bricks: int) -> bool:
        """
        Check if the player has won the game.
        
        A player wins when all bricks have been destroyed.
        
        Args:
            total_bricks: The total number of bricks in the game
            
        Returns:
            True if all bricks have been destroyed, False otherwise
        """
        # This implementation assumes that each brick destroyed gives 1 point
        # and that the total number of bricks equals the maximum possible score
        return self.value >= total_bricks

    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.
        
        In this basic implementation, the player loses when the ball falls
        below the paddle. This would typically be determined by the game loop
        rather than the score system itself.
        
        Returns:
            False in this basic implementation, as loss condition is handled elsewhere
        """
        # Basic implementation - in a more complex game this might check
        # if lives have been exhausted or ball has fallen below paddle
        return False