"""Score tracking and win/loss conditions for the brick breaker game."""

from typing import List


class Score:
    """Tracks the player's score and determines game end conditions."""

    def __init__(self, initial_score: int = 0):
        """Initialize the score tracker.
        
        Args:
            initial_score: The starting score value.
        """
        self._current_score = initial_score
        self._max_score = 0

    @property
    def current_score(self) -> int:
        """Get the current score.
        
        Returns:
            The current score value.
        """
        return self._current_score

    @property
    def max_score(self) -> int:
        """Get the maximum possible score.
        
        Returns:
            The maximum possible score value.
        """
        return self._max_score

    def update(self, points: int) -> None:
        """Update the score by adding points.
        
        Args:
            points: The number of points to add to the score.
        """
        self._current_score += points
        if self._current_score > self._max_score:
            self._max_score = self._current_score

    def is_win(self, bricks: List['Brick']) -> bool:
        """Check if the player has won the game.
        
        Args:
            bricks: List of all bricks in the game.
            
        Returns:
            True if all bricks have been destroyed, False otherwise.
        """
        return all(brick.destroyed for brick in bricks)

    def is_loss(self, ball_y_position: float, screen_height: int) -> bool:
        """Check if the player has lost the game.
        
        Args:
            ball_y_position: The current Y position of the ball.
            screen_height: The height of the game screen.
            
        Returns:
            True if the ball has passed the bottom of the screen, False otherwise.
        """
        return ball_y_position > screen_height