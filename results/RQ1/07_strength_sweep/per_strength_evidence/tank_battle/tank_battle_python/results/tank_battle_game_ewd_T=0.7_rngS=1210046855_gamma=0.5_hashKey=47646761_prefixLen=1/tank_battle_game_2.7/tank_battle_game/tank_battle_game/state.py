"""
Game state management module for the tank battle game.

This module implements the logic for updating and managing the game state.
"""

from typing import Dict, Any, List
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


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
        self._entities = {
            "tanks": [],
            "projectiles": []
        }
        
    def update(self, tank: Tank = None, projectiles: List[Projectile] = None) -> None:
        """
        Update the game state based on current game entities.
        
        Args:
            tank: The tank object to include in state tracking
            projectiles: List of projectile objects to include in state tracking
        """
        # Update game running status
        self._game_running = True
        
        # Update scores if needed
        # In a real implementation, this would be based on game events
        
        # Update entity tracking
        if tank is not None:
            self._entities["tanks"].append(tank)
            
        if projectiles is not None:
            self._entities["projectiles"].extend(projectiles)
            
        # Update entity states
        self._update_entity_states()
        
    def _update_entity_states(self) -> None:
        """Update the internal state representations of tracked entities."""
        # This method would contain logic to update internal representations
        # of tanks and projectiles for state tracking purposes
        pass
        
    def get_game_status(self) -> bool:
        """
        Get the current game running status.
        
        Returns:
            True if the game is running, False otherwise
        """
        return self._game_running
        
    def get_scores(self) -> Dict[str, int]:
        """
        Get the current game scores.
        
        Returns:
            Dictionary containing player and enemy scores
        """
        return self._scores.copy()
        
    def get_entities(self) -> Dict[str, List[Any]]:
        """
        Get the current tracked entities.
        
        Returns:
            Dictionary containing lists of tracked tanks and projectiles
        """
        return self._entities.copy()
        
    def set_game_status(self, status: bool) -> None:
        """
        Set the game running status.
        
        Args:
            status: New game running status
        """
        self._game_running = status
        
    def add_score(self, player: str, points: int) -> None:
        """
        Add points to a player's score.
        
        Args:
            player: Player identifier ("player" or "enemy")
            points: Points to add to the player's score
        """
        if player in self._scores:
            self._scores[player] += points
            
    def reset_scores(self) -> None:
        """Reset all scores to zero."""
        self._scores = {"player": 0, "enemy": 0}
        
    def reset_entities(self) -> None:
        """Clear all tracked entities."""
        self._entities = {
            "tanks": [],
            "projectiles": []
        }