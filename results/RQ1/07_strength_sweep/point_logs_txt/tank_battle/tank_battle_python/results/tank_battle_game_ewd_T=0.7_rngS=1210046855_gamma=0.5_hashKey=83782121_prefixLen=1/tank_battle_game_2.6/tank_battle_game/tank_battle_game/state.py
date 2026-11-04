"""
Game state management module for the tank battle game.

This module implements the game state tracking and update logic.
"""

from typing import Optional


class State:
    """Manages the overall game state including initialization, updates, and finalization."""
    
    def __init__(self, max_game_time: float = 60.0, initial_health: int = 100) -> None:
        """Initialize the game state.
        
        Args:
            max_game_time: Maximum time allowed for the game in seconds
            initial_health: Initial health points for the player tank
        """
        self._max_game_time: float = max_game_time
        self._initial_health: int = initial_health
        self._current_time: float = 0.0
        self._game_over: bool = False
        self._collision_count: int = 0
        self._player_health: int = initial_health
        
    def initialize(self) -> None:
        """Initialize the game state at the beginning of the game."""
        self._current_time = 0.0
        self._game_over = False
        self._collision_count = 0
        self._player_health = self._initial_health
        
    def update(self, delta_time: float = 1.0) -> None:
        """Update the game state based on elapsed time.
        
        Args:
            delta_time: Time elapsed since last update in seconds
        """
        self._current_time += delta_time
        
        # Check if game time has exceeded maximum
        if self._current_time >= self._max_game_time:
            self._game_over = True
            
    def update_collision(self) -> None:
        """Update the game state when a collision occurs."""
        self._collision_count += 1
        
    def is_game_over(self) -> bool:
        """Check if the game has ended.
        
        Returns:
            True if the game is over, False otherwise
        """
        return self._game_over
        
    def finalize(self) -> None:
        """Finalize the game state at the end of the game."""
        # In a more complex implementation, this could save scores or stats
        pass
        
    def get_player_health(self) -> int:
        """Get the current health of the player tank.
        
        Returns:
            Current health points of the player tank
        """
        return self._player_health
        
    def set_player_health(self, health: int) -> None:
        """Set the player tank's health.
        
        Args:
            health: New health value for the player tank
        """
        self._player_health = max(0, health)
        
    def get_collision_count(self) -> int:
        """Get the total number of collisions detected.
        
        Returns:
            Number of collisions that have occurred
        """
        return self._collision_count
        
    def get_current_time(self) -> float:
        """Get the current game time.
        
        Returns:
            Current game time in seconds
        """
        return self._current_time