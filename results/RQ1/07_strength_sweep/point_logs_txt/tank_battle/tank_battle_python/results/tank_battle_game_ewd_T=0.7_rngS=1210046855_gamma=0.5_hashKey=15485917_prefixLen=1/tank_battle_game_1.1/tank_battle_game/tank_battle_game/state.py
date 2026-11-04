"""
Game state management module for the tank battle game.

This module implements the game state update functionality
as specified in the pure rule requirements.
"""

from typing import Dict, Any
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision


class State:
    """
    Manages the overall game state and updates it based on game events.
    
    This class handles updating game state information such as scores,
    health, and other game-related data.
    """

    def __init__(self) -> None:
        """
        Initialize the game state manager.
        """
        self._game_data: Dict[str, Any] = {
            "score": 0,
            "health": 100,
            "game_over": False,
            "winner": None
        }

    def update(self, tank: Tank, projectile: Projectile, 
               collision: Collision, boundaries: tuple) -> None:
        """
        Update the game state based on current game objects and events.
        
        Args:
            tank: The tank object in the game.
            projectile: The projectile object in the game.
            collision: The collision detector instance.
            boundaries: Tuple of (left, right, top, bottom) game boundaries.
        """
        # Check if projectile hit a wall
        if collision.detect_projectile_wall_collision(projectile, boundaries):
            self._game_data["score"] += 10
            # Reset projectile position or mark for removal
            # In a more complete implementation, we would handle projectile lifecycle
            
        # Check if projectile hit tank
        if collision.detect_tank_projectile_collision(tank, projectile):
            self._game_data["health"] -= 25
            self._game_data["score"] += 50
            
            # Check if tank is destroyed
            if self._game_data["health"] <= 0:
                self._game_data["game_over"] = True
                self._game_data["winner"] = "Projectile"
                
        # Update score based on time or other factors if needed
        # This is a placeholder for more complex scoring logic
        self._game_data["score"] += 1

    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            Dict containing current game state information.
        """
        return self._game_data.copy()

    def reset(self) -> None:
        """
        Reset the game state to initial values.
        """
        self._game_data = {
            "score": 0,
            "health": 100,
            "game_over": False,
            "winner": None
        }