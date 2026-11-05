"""Score management and win/loss conditions for the brick breaker game."""

from typing import Optional


class Score:
    """Manages the score and win/loss conditions in the brick breaker game."""
    
    def __init__(self, initial_score: int = 0):
        """Initialize the score manager.
        
        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._max_bricks = 0
        self._bricks_destroyed = 0
        self._game_over = False
        self._win = False
    
    def update(self, points: int = 10) -> None:
        """Update the score by adding points.
        
        Args:
            points: Points to add to the current score (default: 10)
        """
        self._score += points
    
    def increment_bricks_destroyed(self) -> None:
        """Increment the count of destroyed bricks."""
        self._bricks_destroyed += 1
        # Check for win condition
        if self._bricks_destroyed >= self._max_bricks and self._max_bricks > 0:
            self._win = True
    
    def set_max_bricks(self, count: int) -> None:
        """Set the total number of bricks in the level.
        
        Args:
            count: Total number of bricks in the level
        """
        self._max_bricks = count
    
    def get_score(self) -> int:
        """Get the current score.
        
        Returns:
            int: Current score value
        """
        return self._score
    
    def is_game_over(self) -> bool:
        """Check if the game is over (player lost).
        
        Returns:
            bool: True if game is over, False otherwise
        """
        return self._game_over
    
    def is_win(self) -> bool:
        """Check if the player has won.
        
        Returns:
            bool: True if player has won, False otherwise
        """
        return self._win
    
    def lose(self) -> None:
        """Set the game over condition."""
        self._game_over = True
    
    def reset(self) -> None:
        """Reset the score and game state."""
        self._score = 0
        self._bricks_destroyed = 0
        self._game_over = False
        self._win = False