"""
Game state management module for the tank battle game.

This module implements the game state update logic, managing the overall game state
and coordinating state changes based on game events.
"""

from typing import Dict, Any, Optional


class State:
    """
    Game state management class for tracking and updating game conditions.
    
    This class encapsulates the game's current state and provides methods to
    update and manage various game properties such as scores, health, and game status.
    """
    
    def __init__(self, initial_score: int = 0, initial_health: int = 100) -> None:
        """
        Initialize the game state with default values.
        
        Args:
            initial_score (int): Initial score of the game. Defaults to 0.
            initial_health (int): Initial health points. Defaults to 100.
        """
        self._score = initial_score
        self._health = initial_health
        self._game_over = False
        self._winner = None
    
    def update(self, 
               collision_detected: bool = False,
               projectile_fired: bool = False,
               tank_moved: bool = False) -> Dict[str, Any]:
        """
        Update the game state based on recent events.
        
        Args:
            collision_detected (bool): Whether a collision was detected. Defaults to False.
            projectile_fired (bool): Whether a projectile was fired. Defaults to False.
            tank_moved (bool): Whether the tank moved. Defaults to False.
            
        Returns:
            Dict[str, Any]: A dictionary containing the updated game state information.
        """
        # Update score based on events
        if collision_detected:
            self._score += 10
        
        # Update health based on events (simplified logic)
        if collision_detected:
            self._health -= 5
        
        # Check for game over condition
        if self._health <= 0:
            self._game_over = True
            self._winner = "Enemy"
        
        # Return current state
        return {
            "score": self._score,
            "health": self._health,
            "game_over": self._game_over,
            "winner": self._winner
        }
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            Dict[str, Any]: A dictionary containing the current game state information.
        """
        return {
            "score": self._score,
            "health": self._health,
            "game_over": self._game_over,
            "winner": self._winner
        }
    
    def reset(self) -> None:
        """
        Reset the game state to initial values.
        """
        self._score = 0
        self._health = 100
        self._game_over = False
        self._winner = None