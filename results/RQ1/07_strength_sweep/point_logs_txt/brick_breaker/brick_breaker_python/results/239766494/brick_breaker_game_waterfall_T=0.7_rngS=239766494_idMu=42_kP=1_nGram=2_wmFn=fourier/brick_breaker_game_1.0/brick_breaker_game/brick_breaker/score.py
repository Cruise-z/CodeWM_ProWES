"""Score tracking and game outcome logic for the brick breaker game."""

import pygame


class Score:
    """Tracks the player's score and determines game outcomes."""

    def __init__(self, initial_value: int = 0) -> None:
        """Initialize the score with an optional starting value.
        
        Args:
            initial_value: The initial score value. Defaults to 0.
        """
        self.value = initial_value

    def update(self, points: int) -> None:
        """Add points to the current score.
        
        Args:
            points: The number of points to add to the score.
        """
        self.value += points

    def is_win(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """Determine if the player has won the game.
        
        Args:
            bricks_destroyed: The number of bricks that have been destroyed.
            total_bricks: The total number of bricks in the game.
            
        Returns:
            True if all bricks have been destroyed, False otherwise.
        """
        return bricks_destroyed >= total_bricks

    def is_loss(self, balls_lost: int, max_balls: int) -> bool:
        """Determine if the player has lost the game.
        
        Args:
            balls_lost: The number of balls that have been lost.
            max_balls: The maximum number of balls allowed in the game.
            
        Returns:
            True if all allowed balls have been lost, False otherwise.
        """
        return balls_lost >= max_balls