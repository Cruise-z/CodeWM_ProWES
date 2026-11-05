"""
Score tracking and game end conditions for the Brick Breaker game.

This module defines the Score class which handles scoring logic,
checking win/lose conditions, and managing the game state based on score.
"""

import pygame
from typing import List, Tuple


class Score:
    """
    Represents the scoring system in the Brick Breaker game.
    
    This class tracks the player's score, checks for win/lose conditions,
    and manages the game state based on the score.
    """

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize the score with an optional initial value.
        
        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score

    @property
    def value(self) -> int:
        """
        Get the current score value.
        
        Returns:
            Current score as an integer
        """
        return self._score

    def update(self, points: int) -> None:
        """
        Update the score by adding the specified points.
        
        Args:
            points: Number of points to add to the score
        """
        self._score += points

    def is_win(self, bricks: List['Brick']) -> bool:
        """
        Check if the player has won the game.
        
        A player wins when all bricks have been destroyed.
        
        Args:
            bricks: List of brick objects in the game
            
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return all(brick.destroyed for brick in bricks)

    def is_lose(self, ball: 'Ball', screen_height: int) -> bool:
        """
        Check if the player has lost the game.
        
        A player loses when the ball goes below the screen boundary.
        
        Args:
            ball: The ball object in the game
            screen_height: Height of the game screen
            
        Returns:
            True if the ball has gone below the screen, False otherwise
        """
        return ball.rect.bottom >= screen_height