"""Score tracking and win/loss conditions for the brick breaker game."""

from typing import List


class Score:
    """Tracks the player's score and determines game win/loss conditions."""

    def __init__(self, initial_score: int = 0) -> None:
        """Initialize the score tracker.
        
        Args:
            initial_score: The starting score for the game (default is 0).
        """
        self._current_score = initial_score
        self._bricks_destroyed = 0
        self._max_bricks = 0

    @property
    def current_score(self) -> int:
        """Get the current score."""
        return self._current_score

    @property
    def bricks_destroyed(self) -> int:
        """Get the number of bricks destroyed."""
        return self._bricks_destroyed

    def update(self, bricks: List['Brick']) -> None:
        """Update the score based on destroyed bricks.
        
        Args:
            bricks: List of all bricks in the game.
        """
        # Count destroyed bricks
        destroyed_count = sum(1 for brick in bricks if brick.is_destroyed)
        
        # Update max bricks if needed
        if destroyed_count > self._max_bricks:
            self._max_bricks = destroyed_count
            
        # Update score only if new bricks were destroyed
        if destroyed_count > self._bricks_destroyed:
            # Calculate points for destroyed bricks (10 points per brick)
            points = (destroyed_count - self._bricks_destroyed) * 10
            self._current_score += points
            self._bricks_destroyed = destroyed_count

    def check_win_condition(self, bricks: List['Brick']) -> bool:
        """Check if all bricks have been destroyed.
        
        Args:
            bricks: List of all bricks in the game.
            
        Returns:
            True if all bricks are destroyed, False otherwise.
        """
        return all(brick.is_destroyed for brick in bricks)

    def check_loss_condition(self, bricks: List['Brick']) -> bool:
        """Check if the game is lost (no bricks left to destroy).
        
        Args:
            bricks: List of all bricks in the game.
            
        Returns:
            True if no bricks are left to destroy, False otherwise.
        """
        return len(bricks) == 0