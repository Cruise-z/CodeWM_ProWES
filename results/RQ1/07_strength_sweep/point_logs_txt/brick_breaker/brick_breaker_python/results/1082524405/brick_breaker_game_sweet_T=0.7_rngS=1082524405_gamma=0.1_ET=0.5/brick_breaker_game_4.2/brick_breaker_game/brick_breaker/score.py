"""
Score tracking and game state management for the Brick Breaker game.

This module handles the scoring system, win/lose conditions,
and overall game state management.
"""

from typing import Optional


class Score:
    """
    Manages the player's score and game state in the Brick Breaker game.
    
    This class tracks the current score, determines win/lose conditions,
    and provides methods for updating the score based on game events.
    """

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize a new Score instance.
        
        Args:
            initial_score: Starting score for the game (default: 0)
        """
        self._score = initial_score
        self._game_won = False
        self._game_lost = False

    @property
    def value(self) -> int:
        """
        Get the current score.
        
        Returns:
            The current score value
        """
        return self._score

    @property
    def game_won(self) -> bool:
        """
        Check if the game has been won.
        
        Returns:
            True if the game has been won, False otherwise
        """
        return self._game_won

    @property
    def game_lost(self) -> bool:
        """
        Check if the game has been lost.
        
        Returns:
            True if the game has been lost, False otherwise
        """
        return self._game_lost

    def update(self, points: int) -> None:
        """
        Update the score by adding the specified points.
        
        Args:
            points: Number of points to add to the score
        """
        self._score += points

    def check_win_condition(self, active_bricks: int) -> None:
        """
        Check if the player has won the game.
        
        The game is won when all bricks have been destroyed.
        
        Args:
            active_bricks: Number of bricks that are still active
        """
        if active_bricks <= 0:
            self._game_won = True

    def check_loss_condition(self, ball_lives: int) -> None:
        """
        Check if the player has lost the game.
        
        The game is lost when the ball has no more lives.
        
        Args:
            ball_lives: Number of remaining lives for the ball
        """
        if ball_lives <= 0:
            self._game_lost = True

    def reset(self) -> None:
        """
        Reset the score and game state to initial values.
        """
        self._score = 0
        self._game_won = False
        self._game_lost = False