"""
Game state management module for the tank battle game.

This module implements the game state tracking and updates
including initialization, updating, and finalization logic.
"""

from typing import Optional


class State:
    """Manages the overall game state including health, score, and game status."""
    
    def __init__(self, initial_health: int = 100, max_score: int = 1000) -> None:
        """Initialize the game state.
        
        Args:
            initial_health: Initial health points for the player tank
            max_score: Maximum score achievable in the game
        """
        self._health = initial_health
        self._score = 0
        self._max_score = max_score
        self._game_over = False
        self._finalized = False
        
    def initialize(self) -> None:
        """Initialize the game state at the start of a new game."""
        self._health = 100
        self._score = 0
        self._game_over = False
        self._finalized = False
        
    def update(self) -> None:
        """Update the game state during each frame of the game loop."""
        # In a more complex game, this could handle scoring, timers, etc.
        # For now, we just ensure the state remains valid
        if self._health <= 0:
            self._game_over = True
            
    def update_collision(self) -> None:
        """Update the game state when a collision occurs.
        
        This method is called when a projectile hits a tank.
        """
        # Increase score when a collision occurs
        self._score += 10
        
        # Ensure score doesn't exceed maximum
        if self._score > self._max_score:
            self._score = self._max_score
            
    def should_end(self) -> bool:
        """Check if the game should end.
        
        Returns:
            True if the game should end, False otherwise
        """
        return self._game_over or self._finalized
        
    def finalize(self) -> None:
        """Finalize the game state when the game ends."""
        self._finalized = True
        
    def get_health(self) -> int:
        """Get the current health of the player tank.
        
        Returns:
            Current health points
        """
        return self._health
        
    def get_score(self) -> int:
        """Get the current score of the player.
        
        Returns:
            Current score
        """
        return self._score
        
    def is_game_over(self) -> bool:
        """Check if the game is over.
        
        Returns:
            True if the game is over, False otherwise
        """
        return self._game_over
        
    def is_finalized(self) -> bool:
        """Check if the game has been finalized.
        
        Returns:
            True if the game has been finalized, False otherwise
        """
        return self._finalized