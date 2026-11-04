"""
Game state update module for the tank battle game.

This module implements the State class which handles updating the game state
based on events and interactions during the game.
"""

from typing import Dict, Any, Optional


class State:
    """Manages the overall game state and updates it based on game events."""
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up the initial game state with default values.
        """
        self.game_data: Dict[str, Any] = {
            "score": 0,
            "health": 100,
            "level": 1,
            "game_over": False,
            "winner": None
        }
    
    def update(self, event: Optional[Dict[str, Any]] = None) -> None:
        """
        Update the game state based on the provided event.
        
        Args:
            event: Optional dictionary containing event data that affects game state
        """
        # Handle different types of events
        if event is None:
            # Default update - increment level and health slightly
            self.game_data["level"] = self.game_data.get("level", 1) + 1
            self.game_data["health"] = min(100, self.game_data.get("health", 100) + 1)
        elif event.get("type") == "collision":
            # Handle collision event
            self._handle_collision_event(event)
        elif event.get("type") == "projectile_fired":
            # Handle projectile fired event
            self._handle_projectile_fired_event(event)
        elif event.get("type") == "game_over":
            # Handle game over event
            self._handle_game_over_event(event)
    
    def _handle_collision_event(self, event: Dict[str, Any]) -> None:
        """Handle collision events by reducing health."""
        damage = event.get("damage", 10)
        current_health = self.game_data.get("health", 100)
        new_health = max(0, current_health - damage)
        self.game_data["health"] = new_health
        
        # Check if game over condition is met
        if new_health <= 0:
            self.game_data["game_over"] = True
            self.game_data["winner"] = "Enemy"
    
    def _handle_projectile_fired_event(self, event: Dict[str, Any]) -> None:
        """Handle projectile fired events by increasing score."""
        points = event.get("points", 5)
        current_score = self.game_data.get("score", 0)
        self.game_data["score"] = current_score + points
    
    def _handle_game_over_event(self, event: Dict[str, Any]) -> None:
        """Handle game over events."""
        self.game_data["game_over"] = True
        self.game_data["winner"] = event.get("winner", "Unknown")
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            Dictionary containing the current game state data
        """
        return self.game_data.copy()
    
    def reset(self) -> None:
        """Reset the game state to initial values."""
        self.game_data = {
            "score": 0,
            "health": 100,
            "level": 1,
            "game_over": False,
            "winner": None
        }