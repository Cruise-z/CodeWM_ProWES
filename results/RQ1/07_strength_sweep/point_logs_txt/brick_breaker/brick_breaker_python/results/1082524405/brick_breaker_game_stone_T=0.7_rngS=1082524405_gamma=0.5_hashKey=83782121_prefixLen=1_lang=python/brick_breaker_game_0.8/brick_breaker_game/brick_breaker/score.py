"""
Score tracking and game end conditions for the Brick Breaker game.

This module defines the Score class which handles scoring logic,
checking win/lose conditions, and managing the score state.
"""

from typing import List


class Score:
    """
    Represents the score tracking system for the Brick Breaker game.
    
    This class manages the player's score, checks for win/lose conditions,
    and provides methods to update the score based on game events.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score (int): Starting score value. Defaults to 0.
        """
        self._score = initial_score

    @property
    def value(self) -> int:
        """
        Get the current score value.
        
        Returns:
            int: The current score.
        """
        return self._score

    def update(self, points: int) -> None:
        """
        Update the score by adding points.
        
        Args:
            points (int): Points to add to the current score.
        """
        self._score += points

    def is_win(self, bricks: List['Brick']) -> bool:
        """
        Check if the player has won the game.
        
        A player wins when all bricks have been destroyed.
        
        Args:
            bricks (List[Brick]): List of all bricks in the game.
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise.
        """
        return all(brick.destroyed for brick in bricks)

    def is_loss(self, ball_y: float, screen_height: float) -> bool:
        """
        Check if the player has lost the game.
        
        A player loses when the ball falls below the screen.
        
        Args:
            ball_y (float): Current y-coordinate of the ball.
            screen_height (float): Height of the game screen.
            
        Returns:
            bool: True if ball has fallen below the screen, False otherwise.
        """
        return ball_y > screen_height