"""
Game state management module for the tank battle game.

This module implements the game state updates and management logic.
"""

from typing import Optional


class State:
    """Manages the overall game state including initialization, updates, and finalization."""
    
    def __init__(self, max_time: int = 1000, initial_health: int = 100) -> None:
        """Initialize the game state.
        
        Args:
            max_time: Maximum time allowed for the game
            initial_health: Initial health for the player tank
        """
        self._max_time = max_time
        self._current_time = 0
        self._player_health = initial_health
        self._game_over = False
        self._collision_count = 0
        
    def initialize(self) -> None:
        """Initialize the game state at the start of the game."""
        self._current_time = 0
        self._player_health = 100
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
        # Game ends if max time is reached or player health is depleted
        if self._current_time >= self._max_time:
            self._game_over = True
        elif self._player_health <= 0:
            self._game_over = True
            
        return self._game_over
        
    def finalize(self) -> None:
        """Finalize the game state at the end of the game."""
        # Could include score calculation, saving high scores, etc.
        pass
        
    def get_player_health(self) -> int:
        """Get the current player health.
        
        Returns:
            Current health points of the player
        """
        return self._player_health
        
    def set_player_health(self, health: int) -> None:
        """Set the player's health.
        
        Args:
            health: New health value
        """
        self._player_health = health
        
    def get_collision_count(self) -> int:
        """Get the total number of collisions.
        
        Returns:
            Number of collisions that have occurred
        """
        return self._collision_count
        
    def get_current_time(self) -> int:
        """Get the current game time.
        
        Returns:
            Current game time
        """
        return self._current_time