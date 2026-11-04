"""Score management and win/loss conditions for the brick breaker game."""

from typing import Optional


class Score:
    """Manages the score and game state conditions."""
    
    def __init__(self, initial_score: int = 0):
        """Initialize the score manager.
        
        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._lives = 3
        self._bricks_destroyed = 0
        self._max_bricks = 0
        
    def update(self, points: int, bricks_destroyed: int = 0) -> None:
        """Update the score and track destroyed bricks.
        
        Args:
            points: Points to add to the current score
            bricks_destroyed: Number of bricks destroyed in this update (default: 0)
        """
        self._score += points
        self._bricks_destroyed += bricks_destroyed
        
    def lose_life(self) -> None:
        """Decrease the player's lives by one."""
        self._lives -= 1
        
    def reset_lives(self) -> None:
        """Reset the player's lives to the starting value."""
        self._lives = 3
        
    def get_score(self) -> int:
        """Get the current score.
        
        Returns:
            int: Current score value
        """
        return self._score
        
    def get_lives(self) -> int:
        """Get the remaining lives.
        
        Returns:
            int: Remaining lives
        """
        return self._lives
        
    def get_bricks_destroyed(self) -> int:
        """Get the number of bricks destroyed.
        
        Returns:
            int: Number of destroyed bricks
        """
        return self._bricks_destroyed
        
    def set_max_bricks(self, count: int) -> None:
        """Set the total number of bricks in the level.
        
        Args:
            count: Total number of bricks in the level
        """
        self._max_bricks = count
        
    def is_game_over(self) -> bool:
        """Check if the game is over (no lives left).
        
        Returns:
            bool: True if game is over, False otherwise
        """
        return self._lives <= 0
        
    def is_level_complete(self) -> bool:
        """Check if the level is complete (all bricks destroyed).
        
        Returns:
            bool: True if level is complete, False otherwise
        """
        return self._bricks_destroyed >= self._max_bricks
        
    def reset(self) -> None:
        """Reset score, lives, and brick counts."""
        self._score = 0
        self._lives = 3
        self._bricks_destroyed = 0
        self._max_bricks = 0