"""
Score management for the Brick Breaker game.

This module defines the Score class which handles tracking the player's score
and determining win/lose conditions based on the game state.
"""

import pygame
from typing import Optional


class Score:
    """Manages the score and game state for the Brick Breaker game."""

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize the score manager.

        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._game_over = False
        self._win = False

    @property
    def value(self) -> int:
        """
        Get the current score value.

        Returns:
            Current score
        """
        return self._score

    @property
    def game_over(self) -> bool:
        """
        Check if the game is over.

        Returns:
            True if game is over, False otherwise
        """
        return self._game_over

    @property
    def win(self) -> bool:
        """
        Check if the player has won.

        Returns:
            True if player has won, False otherwise
        """
        return self._win

    def update(self, points: int = 10) -> None:
        """
        Update the score by adding points.

        Args:
            points: Points to add to the score (default: 10)
        """
        self._score += points

    def check_win_condition(self, bricks_destroyed: int, total_bricks: int) -> None:
        """
        Check if the player has won the game.

        Args:
            bricks_destroyed: Number of bricks that have been destroyed
            total_bricks: Total number of bricks in the game
        """
        if bricks_destroyed >= total_bricks:
            self._win = True
            self._game_over = True

    def check_lose_condition(self, ball_y_position: float, screen_height: float) -> None:
        """
        Check if the player has lost the game.

        Args:
            ball_y_position: Current y-position of the ball
            screen_height: Height of the game screen
        """
        if ball_y_position > screen_height:
            self._game_over = True