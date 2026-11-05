"""Score tracking and win/loss conditions for the Brick Breaker game."""

import pygame
from typing import List


class Score:
    """Tracks the player's score and determines game win/loss conditions."""

    def __init__(self, initial_score: int = 0) -> None:
        """Initialize the score tracker.

        Args:
            initial_score: The starting score for the game.
        """
        self.current_score = initial_score
        self.font = pygame.font.Font(None, 36)

    def update(self, points: int) -> None:
        """Update the score by adding points.

        Args:
            points: The number of points to add to the current score.
        """
        self.current_score += points

    def get_score(self) -> int:
        """Get the current score.

        Returns:
            int: The current score.
        """
        return self.current_score

    def is_game_won(self, bricks: List[object]) -> bool:
        """Check if the game has been won (all bricks destroyed).

        Args:
            bricks: A list of brick objects to check.

        Returns:
            bool: True if all bricks are destroyed, False otherwise.
        """
        return all(brick.destroyed for brick in bricks)

    def is_game_over(self, ball_y: float, screen_height: float) -> bool:
        """Check if the game is over (ball went below the screen).

        Args:
            ball_y: The y-coordinate of the ball.
            screen_height: The height of the game screen.

        Returns:
            bool: True if the ball is below the screen, False otherwise.
        """
        return ball_y > screen_height