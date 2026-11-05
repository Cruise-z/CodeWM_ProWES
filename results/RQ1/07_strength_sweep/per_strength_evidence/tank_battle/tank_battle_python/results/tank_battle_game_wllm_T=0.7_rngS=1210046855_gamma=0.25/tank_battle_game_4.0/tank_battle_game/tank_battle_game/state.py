"""
Game state update module for the tank battle game.

This module implements the game state management rules.
"""

from typing import List, Dict, Any
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision


class State:
    """Manages the game state updates based on game events."""
    
    def __init__(self) -> None:
        """Initialize the game state manager."""
        self._game_data = {
            "score": 0,
            "round": 1,
            "is_game_over": False
        }
    
    def update(self, tank: Tank, projectiles: List[Projectile], 
              collisions: List[tuple]) -> Dict[str, Any]:
        """Update the game state based on current game entities and events.
        
        Args:
            tank: The main tank in the game.
            projectiles: A list of active projectiles.
            collisions: A list of detected collisions between tanks and projectiles.
            
        Returns:
            A dictionary containing the updated game state data.
        """
        # Update score based on collisions
        if collisions:
            self._game_data["score"] += len(collisions) * 10
        
        # Check for game over conditions
        # For example, if tank is destroyed or time limit reached
        # This is a simplified version - in a real game, this would be more complex
        if self._game_data["score"] >= 100:  # Example win condition
            self._game_data["is_game_over"] = True
        elif len(projectiles) > 50:  # Example max projectiles limit
            self._game_data["is_game_over"] = True
        
        # Update round if needed (simplified)
        if self._game_data["is_game_over"]:
            self._game_data["round"] += 1
        
        return self._game_data.copy()