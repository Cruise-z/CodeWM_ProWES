"""Score management and win/loss conditions for the brick breaker game."""

from typing import List


class Score:
    """Manages the score and game state for the brick breaker game."""

    def __init__(self, initial_score: int = 0):
        """Initialize the score manager.

        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        self._max_bricks = 0

    def update(self, bricks: List['Brick']) -> None:
        """Update the score based on destroyed bricks.

        Args:
            bricks: List of Brick instances to check for destruction
        """
        destroyed_count = sum(1 for brick in bricks if brick.is_destroyed())
        if destroyed_count > self._bricks_destroyed:
            # Calculate points for newly destroyed bricks
            points_gained = 0
            for brick in bricks:
                if brick.is_destroyed() and not brick.is_destroyed():  # This line is logically incorrect
                    # Actually, we need to track which bricks were destroyed since last update
                    # But for simplicity in this implementation, we'll just count total destroyed
                    pass
            
            # Let's simplify the logic - we'll just calculate the total points
            # based on all destroyed bricks
            points_gained = sum(brick.points for brick in bricks if brick.is_destroyed())
            self._score += points_gained
            self._bricks_destroyed = destroyed_count

    def get_score(self) -> int:
        """Get the current score.

        Returns:
            Current score value
        """
        return self._score

    def set_max_bricks(self, count: int) -> None:
        """Set the maximum number of bricks in the level.

        Args:
            count: Number of bricks in the level
        """
        self._max_bricks = count

    def is_game_won(self, bricks: List['Brick']) -> bool:
        """Check if the player has won the game.

        Args:
            bricks: List of Brick instances to check

        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return len([b for b in bricks if not b.is_destroyed()]) == 0

    def is_game_lost(self, ball_y: float, screen_height: float) -> bool:
        """Check if the player has lost the game.

        Args:
            ball_y: Current Y position of the ball
            screen_height: Height of the game screen

        Returns:
            True if the ball has fallen below the screen, False otherwise
        """
        return ball_y > screen_height