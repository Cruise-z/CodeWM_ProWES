"""
Game state update module for the tank battle game.

This module implements the State class which handles updating the game state
based on events and conditions during gameplay.
"""

from typing import Dict, Any, Optional


class State:
    """Manages the game state updates and tracking."""

    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up the initial game state with default values.
        """
        self._game_data: Dict[str, Any] = {
            "score": 0,
            "round": 1,
            "game_over": False,
            "winner": None
        }

    def update(self, 
               collision_detected: bool = False,
               tank_destroyed: bool = False,
               projectile_destroyed: bool = False) -> None:
        """
        Update the game state based on current events.
        
        Args:
            collision_detected: Whether a collision occurred
            tank_destroyed: Whether the tank was destroyed
            projectile_destroyed: Whether the projectile was destroyed
        """
        # Increment score if collision occurred
        if collision_detected:
            self._game_data["score"] += 10
            
        # Check if tank was destroyed
        if tank_destroyed:
            self._game_data["game_over"] = True
            self._game_data["winner"] = "projectile"
            
        # Check if projectile was destroyed
        if projectile_destroyed:
            self._game_data["game_over"] = True
            self._game_data["winner"] = "tank"
            
        # Advance to next round if game is not over
        if not self._game_data["game_over"]:
            self._game_data["round"] += 1

    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            Dictionary containing current game state information
        """
        return self._game_data.copy()

    def reset(self) -> None:
        """
        Reset the game state to initial values.
        """
        self._game_data = {
            "score": 0,
            "round": 1,
            "game_over": False,
            "winner": None
        }