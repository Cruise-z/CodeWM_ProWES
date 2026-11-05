"""
Game state update module for the tank battle game.

This module implements the State class which handles updating the game state
based on game events and interactions.
"""

from typing import List, Dict, Any
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision


class State:
    """Handles game state updates and management."""
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up default game state parameters.
        """
        self._game_running = True
        self._score = 0
        self._round_number = 1
    
    def update(self, tank: Tank, projectiles: List[Projectile], 
               collisions: List[tuple]) -> None:
        """
        Update the game state based on current game conditions.
        
        Args:
            tank: The tank object in the game
            projectiles: A list of active projectiles
            collisions: A list of detected collisions between projectiles and the tank
        """
        # Update score based on collisions
        if collisions:
            self._score += len(collisions)
        
        # Update round number (simplified logic)
        if self._score >= 10:
            self._round_number += 1
            self._score = 0  # Reset score for next round
        
        # Check if game should continue running
        # In a more complex implementation, this might check for win/lose conditions
        if self._round_number > 5:
            self._game_running = False
    
    def get_state_data(self) -> Dict[str, Any]:
        """
        Get current game state data for external consumption.
        
        Returns:
            A dictionary containing current game state information.
        """
        return {
            "game_running": self._game_running,
            "score": self._score,
            "round_number": self._round_number
        }
    
    def reset(self) -> None:
        """
        Reset the game state to initial values.
        
        This method resets all game state variables to their default values.
        """
        self._game_running = True
        self._score = 0
        self._round_number = 1