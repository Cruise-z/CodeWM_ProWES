"""Score tracking and win/loss conditions for the Brick Breaker game."""

from typing import List


class Score:
    """Tracks the player's score and determines game end conditions."""

    def __init__(self, initial_score: int = 0) -> None:
        """Initialize the score tracker.

        Args:
            initial_score: Starting score value.
        """
        self.current_score = initial_score

    def update(self, points: int) -> None:
        """Update the current score by adding points.

        Args:
            points: Points to add to the current score.
        """
        self.current_score += points

    def is_game_won(self, bricks: List['Brick']) -> bool:
        """Check if all bricks have been destroyed.

        Args:
            bricks: List of all bricks in the game.

        Returns:
            bool: True if all bricks are destroyed, False otherwise.
        """
        return all(brick.destroyed for brick in bricks)

    def is_game_over(self, ball_y: float, screen_height: float) -> bool:
        """Check if the game is over due to ball going below the screen.

        Args:
            ball_y: Current y-coordinate of the ball.
            screen_height: Height of the game screen.

        Returns:
            bool: True if the ball has gone below the screen, False otherwise.
        """
        return ball_y > screen_height