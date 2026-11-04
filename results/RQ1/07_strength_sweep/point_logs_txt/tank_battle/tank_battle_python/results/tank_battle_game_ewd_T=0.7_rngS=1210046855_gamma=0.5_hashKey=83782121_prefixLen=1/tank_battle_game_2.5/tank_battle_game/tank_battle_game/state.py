"""
Game state management module for the tank battle game.

This module implements the game state tracking and updates,
managing the overall game flow and conditions.
"""

from typing import Optional


class State:
    """Manages the game state including initialization, updates, and termination."""
    
    def __init__(self, max_time: int = 1000, max_projectiles: int = 10) -> None:
        """Initialize the game state.
        
        Args:
            max_time: Maximum time units for the game
            max_projectiles: Maximum number of projectiles allowed
        """
        self._max_time = max_time
        self._max_projectiles = max_projectiles
        self._current_time = 0
        self._projectile_count = 0
        self._game_over = False
        self._winner: Optional[str] = None
        
    def initialize(self) -> None:
        """Initialize the game state at the beginning of a game session."""
        self._current_time = 0
        self._projectile_count = 0
        self._game_over = False
        self._winner = None
        
    def update(self) -> None:
        """Update the game state for the current frame."""
        self._current_time += 1
        
    def update_collision(self) -> None:
        """Update the game state when a collision occurs."""
        # In a more complex game, this might update scores or trigger effects
        pass
        
    def should_end(self) -> bool:
        """Check if the game should end based on current conditions.
        
        Returns:
            True if the game should end, False otherwise
        """
        # End game if maximum time reached
        if self._current_time >= self._max_time:
            self._game_over = True
            self._winner = "Time Limit Reached"
            return True
            
        # End game if too many projectiles
        if self._projectile_count >= self._max_projectiles:
            self._game_over = True
            self._winner = "Projectile Limit Reached"
            return True
            
        return False
        
    def finalize(self) -> None:
        """Finalize the game state at the end of a game session."""
        # Perform any final cleanup or reporting
        pass
        
    def get_current_time(self) -> int:
        """Get the current game time.
        
        Returns:
            Current game time in time units
        """
        return self._current_time
        
    def get_projectile_count(self) -> int:
        """Get the current count of active projectiles.
        
        Returns:
            Number of active projectiles
        """
        return self._projectile_count
        
    def increment_projectile_count(self) -> None:
        """Increment the projectile counter."""
        self._projectile_count += 1
        
    def decrement_projectile_count(self) -> None:
        """Decrement the projectile counter."""
        if self._projectile_count > 0:
            self._projectile_count -= 1
            
    def is_game_over(self) -> bool:
        """Check if the game is over.
        
        Returns:
            True if the game is over, False otherwise
        """
        return self._game_over
        
    def get_winner(self) -> Optional[str]:
        """Get the winner of the game.
        
        Returns:
            Winner of the game, or None if no winner yet
        """
        return self._winner