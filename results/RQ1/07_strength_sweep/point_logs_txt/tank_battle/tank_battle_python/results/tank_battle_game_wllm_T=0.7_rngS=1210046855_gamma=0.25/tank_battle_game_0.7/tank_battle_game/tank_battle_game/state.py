"""
Game state update module for the tank battle game.

This module implements the State class which handles game state updates
and management during the game lifecycle.
"""

from typing import Dict, Any, Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision


class State:
    """
    Game state management system for the tank battle game.
    
    This class encapsulates the logic for updating and managing the overall
    game state including tracking scores, health, and game progress.
    """
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up the initial game state with default values.
        """
        self._game_over: bool = False
        self._score: int = 0
        self._round_number: int = 1
    
    def update(self, tank: Tank, projectiles: list[Projectile], 
               collisions: Optional[list[tuple[int, int]]] = None) -> None:
        """
        Update the game state based on current game conditions.
        
        Args:
            tank (Tank): The main tank in the game.
            projectiles (list[Projectile]): List of active projectiles.
            collisions (Optional[list[tuple[int, int]]]): List of collision pairs 
                (tank_index, projectile_index) if collisions were detected.
        """
        # Update score based on collisions
        if collisions:
            self._score += len(collisions) * 100
        
        # Check if game should end (e.g., tank health depleted)
        if tank.health <= 0:
            self._game_over = True
        
        # Update round number (simple example - could be more complex)
        # For now, we'll increment after each update cycle
        self._round_number += 1
    
    @property
    def game_over(self) -> bool:
        """
        Get the current game over status.
        
        Returns:
            bool: True if the game is over, False otherwise.
        """
        return self._game_over
    
    @property
    def score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            int: Current score of the game.
        """
        return self._score
    
    @property
    def round_number(self) -> int:
        """
        Get the current round number.
        
        Returns:
            int: Current round number in the game.
        """
        return self._round_number
    
    def get_state_dict(self) -> Dict[str, Any]:
        """
        Get a dictionary representation of the current game state.
        
        Returns:
            Dict[str, Any]: Dictionary containing current game state information.
        """
        return {
            "game_over": self._game_over,
            "score": self._score,
            "round_number": self._round_number
        }
    
    def reset(self) -> None:
        """
        Reset the game state to initial values.
        
        Clears all game progress and resets to starting conditions.
        """
        self._game_over = False
        self._score = 0
        self._round_number = 1