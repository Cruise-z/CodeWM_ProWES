"""
Game state update module for the tank battle game.

This module implements the State class which handles game state updates
and management during the game lifecycle.
"""

from typing import Dict, Any, Optional


class State:
    """Manages the overall game state and updates it accordingly."""
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up initial game state with default values.
        """
        self._game_data: Dict[str, Any] = {
            "score": 0,
            "health": 100,
            "level": 1,
            "game_over": False,
            "winner": None
        }
    
    def update(self, 
               collision_detected: bool = False,
               projectile_fired: bool = False,
               tank_health: Optional[int] = None) -> None:
        """
        Update the game state based on current game events.
        
        Args:
            collision_detected: Flag indicating if a collision occurred
            projectile_fired: Flag indicating if a projectile was fired
            tank_health: Optional new health value for the tank
        """
        # Increment score when projectile is fired
        if projectile_fired:
            self._game_data["score"] += 10
        
        # Decrease health when collision detected
        if collision_detected and tank_health is not None:
            self._game_data["health"] = tank_health
        
        # Check win/lose conditions
        if self._game_data["health"] <= 0:
            self._game_data["game_over"] = True
            self._game_data["winner"] = "Enemy"
        elif self._game_data["score"] >= 100:
            self._game_data["game_over"] = True
            self._game_data["winner"] = "Player"
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            Dictionary containing all current game state data
        """
        return self._game_data.copy()
    
    def reset(self) -> None:
        """
        Reset the game state to initial values.
        """
        self._game_data = {
            "score": 0,
            "health": 100,
            "level": 1,
            "game_over": False,
            "winner": None
        }