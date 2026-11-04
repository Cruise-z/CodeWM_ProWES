"""
Game state management module for the tank battle game.

This module implements the game state updates and management logic.
"""

from typing import Optional


class State:
    """Manages the overall game state including initialization, updates, and finalization."""
    
    def __init__(self, max_time: int = 1000) -> None:
        """Initialize the game state.
        
        Args:
            max_time: Maximum time allowed for the game
        """
        self._max_time = max_time
        self._current_time = 0
        self._game_over = False
        self._collision_count = 0
        
    def initialize(self) -> None:
        """Initialize the game state at the beginning of the game."""
        self._current_time = 0
        self._game_over = False
        self._collision_count = 0
        
    def update(self) -> None:
        """Update the game state for the current frame."""
        self._current_time += 1
        
    def update_collision(self) -> None:
        """Update the game state when a collision occurs."""
        self._collision_count += 1
        
    def should_end(self) -> bool:
        """Check if the game should end.
        
        Returns:
            True if the game should end, False otherwise
        """
        # End game if maximum time reached or game over flag is set
        return self._current_time >= self._max_time or self._game_over
        
    def finalize(self) -> None:
        """Finalize the game state at the end of the game."""
        # Perform any cleanup or final calculations here
        pass
        
    def get_collision_count(self) -> int:
        """Get the number of collisions that have occurred.
        
        Returns:
            Number of collisions
        """
        return self._collision_count
        
    def get_current_time(self) -> int:
        """Get the current game time.
        
        Returns:
            Current game time
        """
        return self._current_time
        
    def set_game_over(self) -> None:
        """Set the game over flag."""
        self._game_over = True