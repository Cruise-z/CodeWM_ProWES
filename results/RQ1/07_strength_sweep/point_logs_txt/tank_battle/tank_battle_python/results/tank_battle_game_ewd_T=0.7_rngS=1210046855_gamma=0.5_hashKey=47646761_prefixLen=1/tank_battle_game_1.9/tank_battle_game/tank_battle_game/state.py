"""
Game state management module for the tank battle game.

This module implements the logic for updating and managing the game state.
"""

from typing import Dict, Any, List
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision


class State:
    """
    Game state management class for the tank battle game.
    
    This class handles the updating and tracking of game state information
    including scores, game status, and entity states.
    """

    def __init__(self) -> None:
        """Initialize the game state with default values."""
        self._game_running = True
        self._scores = {"player": 0, "enemy": 0}
        self._round_number = 1
        self._entities = []

    def update(self, tank: Tank, projectiles: List[Projectile], 
              collision_detector: Collision) -> None:
        """
        Update the game state based on current game entities and conditions.
        
        Args:
            tank: The main tank entity
            projectiles: List of active projectiles
            collision_detector: Collision detection instance
        """
        # Check for game end conditions
        self._check_game_end_conditions(tank, projectiles)
        
        # Update scores if needed (placeholder for actual scoring logic)
        # This would typically check for hits, destroyed enemies, etc.
        self._update_scores(tank, projectiles, collision_detector)
        
        # Update round number (placeholder - could be based on time or events)
        self._round_number += 1

    def _check_game_end_conditions(self, tank: Tank, projectiles: List[Projectile]) -> None:
        """
        Check if the game has reached an end condition.
        
        Args:
            tank: The main tank entity
            projectiles: List of active projectiles
        """
        # Placeholder for game end logic
        # For example, check if tank is destroyed or all enemies eliminated
        pass

    def _update_scores(self, tank: Tank, projectiles: List[Projectile], 
                      collision_detector: Collision) -> None:
        """
        Update game scores based on collisions and game events.
        
        Args:
            tank: The main tank entity
            projectiles: List of active projectiles
            collision_detector: Collision detection instance
        """
        # Placeholder for score update logic
        # This would typically involve checking collisions and awarding points
        pass

    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state as a dictionary.
        
        Returns:
            Dictionary containing current game state information
        """
        return {
            "game_running": self._game_running,
            "scores": self._scores.copy(),  # Return a copy to prevent external modification
            "round_number": self._round_number,
            "entities": self._entities.copy()  # Return a copy to prevent external modification
        }

    def set_state(self, state_dict: Dict[str, Any]) -> None:
        """
        Set the game state from a dictionary.
        
        Args:
            state_dict: Dictionary containing game state information
        """
        self._game_running = state_dict.get("game_running", self._game_running)
        self._scores = state_dict.get("scores", self._scores)
        self._round_number = state_dict.get("round_number", self._round_number)
        self._entities = state_dict.get("entities", self._entities)

    def reset(self) -> None:
        """Reset the game state to initial values."""
        self._game_running = True
        self._scores = {"player": 0, "enemy": 0}
        self._round_number = 1
        self._entities = []

    @property
    def game_running(self) -> bool:
        """Get whether the game is currently running."""
        return self._game_running

    @property
    def scores(self) -> Dict[str, int]:
        """Get the current scores."""
        return self._scores.copy()

    @property
    def round_number(self) -> int:
        """Get the current round number."""
        return self._round_number