"""
Game state update module for the tank battle game.

This module implements the State class which handles updating the game state
based on the current game conditions and events.
"""

from typing import Dict, Any, List
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision


class State:
    """
    Game state management class for the tank battle game.
    
    This class handles updating and maintaining the overall game state,
    including tracking scores, game status, and other relevant information.
    """
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up the initial game state with default values for score,
        game status, and other relevant information.
        """
        self._score = 0
        self._game_over = False
        self._round_number = 1
        self._entities = {}
    
    def update(self, tank: Tank, projectiles: List[Projectile], 
               collision: Collision) -> None:
        """
        Update the game state based on current game conditions.
        
        This method processes the current game state, including checking
        for game over conditions, updating scores, and managing round progression.
        
        Args:
            tank: The main tank object in the game
            projectiles: List of active projectile objects
            collision: Collision detection instance for checking interactions
        """
        # Check if game should end (simple example: if tank is destroyed)
        # In a real implementation, this would check for more complex conditions
        if self._game_over:
            return
        
        # Update score (example: award points for each projectile)
        # This is a placeholder implementation
        self._score += len(projectiles)
        
        # Update round number if needed (placeholder logic)
        # This would typically depend on game progress or events
        self._round_number += 1
        
        # Store current game entities for potential future use
        self._entities = {
            'tank': tank,
            'projectiles': projectiles,
            'collision': collision
        }
    
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            Current score of the game
        """
        return self._score
    
    def is_game_over(self) -> bool:
        """
        Check if the game has ended.
        
        Returns:
            True if the game is over, False otherwise
        """
        return self._game_over
    
    def get_round_number(self) -> int:
        """
        Get the current round number.
        
        Returns:
            Current round number in the game
        """
        return self._round_number
    
    def get_entities(self) -> Dict[str, Any]:
        """
        Get a dictionary of current game entities.
        
        Returns:
            Dictionary containing references to current game entities
        """
        return self._entities.copy()
    
    def reset(self) -> None:
        """
        Reset the game state to initial values.
        
        This method resets all game state variables to their default values,
        effectively starting a new game.
        """
        self._score = 0
        self._game_over = False
        self._round_number = 1
        self._entities.clear()