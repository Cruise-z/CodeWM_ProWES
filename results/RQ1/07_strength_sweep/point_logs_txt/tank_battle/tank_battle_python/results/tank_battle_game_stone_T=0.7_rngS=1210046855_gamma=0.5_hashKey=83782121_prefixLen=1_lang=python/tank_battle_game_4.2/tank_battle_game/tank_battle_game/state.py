"""
Game state update module for the tank battle game.

This module implements the logic for updating game state based on game events.
"""

from typing import Tuple, List, Dict, Any
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision


class State:
    """Manages the game state and updates it based on game events."""
    
    def __init__(self) -> None:
        """Initialize the game state manager."""
        self._game_time = 0.0  # Total elapsed game time in seconds
        self._score = 0  # Current game score
        self._game_over = False  # Whether the game has ended
        self._winner = None  # The winning player/team (if any)
        
    def update(self, dt: float, 
               projectiles: List[Projectile], 
               tanks: List[Tank],
               collision_detector: Collision,
               game_bounds: Tuple[float, float, float, float]) -> None:
        """Update the game state based on time and game events.
        
        Args:
            dt: Time delta in seconds since last update.
            projectiles: List of active projectiles in the game.
            tanks: List of tanks in the game.
            collision_detector: The collision detector instance.
            game_bounds: Tuple of (min_x, max_x, min_y, max_y) representing game boundaries.
        """
        # Update game time
        self._game_time += dt
        
        # Check for projectile boundary collisions
        for projectile in projectiles:
            if not projectile.is_active():
                continue
                
            if collision_detector.detect_projectile_bounds(projectile, game_bounds):
                projectile.set_active(False)
                
        # Check for projectile-tank collisions
        collisions = collision_detector.detect_multiple(projectiles, tanks)
        for proj_idx, tank_idx in collisions:
            # Handle collision - for example, remove projectile and update score
            projectiles[proj_idx].set_active(False)
            self._score += 10  # Award points for hitting a tank
            
        # Check if game should end (example condition)
        # In a real game, this might be based on team scores, health, etc.
        if self._score >= 100:  # Simple win condition
            self._game_over = True
            self._winner = "Player"
            
    def get_game_time(self) -> float:
        """Get the total elapsed game time.
        
        Returns:
            The elapsed game time in seconds.
        """
        return self._game_time
        
    def get_score(self) -> int:
        """Get the current game score.
        
        Returns:
            The current game score.
        """
        return self._score
        
    def is_game_over(self) -> bool:
        """Check if the game has ended.
        
        Returns:
            True if the game is over, False otherwise.
        """
        return self._game_over
        
    def get_winner(self) -> Any:
        """Get the winner of the game.
        
        Returns:
            The winner of the game, or None if no winner yet.
        """
        return self._winner
        
    def reset(self) -> None:
        """Reset the game state to initial values."""
        self._game_time = 0.0
        self._score = 0
        self._game_over = False
        self._winner = None