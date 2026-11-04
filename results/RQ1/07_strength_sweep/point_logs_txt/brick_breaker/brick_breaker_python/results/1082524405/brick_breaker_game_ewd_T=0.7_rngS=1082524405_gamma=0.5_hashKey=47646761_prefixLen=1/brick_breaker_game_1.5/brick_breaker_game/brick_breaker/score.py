"""
Score tracking and game end conditions for the Brick Breaker game.

This module defines the Score class which handles scoring logic,
win/loss conditions, and score updates during gameplay.
"""

import pygame
from typing import List


class Score:
    """
    Tracks the player's score and game state in the Brick Breaker game.
    
    This class manages the current score, determines win/lose conditions,
    and updates the score based on brick destruction.
    """

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize the score tracker with an optional initial score.
        
        Args:
            initial_score: Starting score value (default: 0)
        """
        self.current_score = initial_score
        self.lives = 3
        self.game_over = False
        self.win = False

    def update(self, bricks: List['Brick']) -> None:
        """
        Update the score based on destroyed bricks and check game conditions.
        
        Args:
            bricks: List of brick objects to check for destruction status
        """
        # Count destroyed bricks and update score
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        self.current_score = destroyed_count * 10
        
        # Check win condition - all bricks destroyed
        if all(brick.destroyed for brick in bricks):
            self.win = True
            
        # Check lose condition - no lives remaining
        if self.lives <= 0:
            self.game_over = True

    def lose_life(self) -> None:
        """
        Decrease the player's remaining lives.
        
        This method should be called when the ball goes below the paddle.
        """
        self.lives -= 1
        if self.lives <= 0:
            self.game_over = True

    def reset(self) -> None:
        """
        Reset the score and game state to initial values.
        
        This method resets the score to zero, restores all lives,
        and clears win/lose flags.
        """
        self.current_score = 0
        self.lives = 3
        self.game_over = False
        self.win = False