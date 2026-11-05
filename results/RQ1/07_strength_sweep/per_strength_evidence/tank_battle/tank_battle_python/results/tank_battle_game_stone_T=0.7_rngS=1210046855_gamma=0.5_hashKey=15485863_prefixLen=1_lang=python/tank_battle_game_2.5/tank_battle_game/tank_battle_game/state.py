"""
Game state management module for the tank battle game.

This module implements the State class with methods to update and manage
the overall game state.
"""

from typing import Dict, Any


class State:
    """Manages the overall game state including scores, rounds, and game status."""
    
    def __init__(self) -> None:
        """
        Initialize the game state.
        
        Sets up default values for game statistics and status flags.
        """
        self.score: int = 0
        self.round: int = 1
        self.is_game_over: bool = False
        self.tank_health: int = 100
        self.projectiles_fired: int = 0
        
    def update(self) -> None:
        """
        Update the game state based on current game conditions.
        
        This method handles state transitions and updates game statistics
        such as score, round number, and health.
        """
        # Example state updates - in a real implementation this would be more complex
        # For now we just increment the round number
        self.round += 1
        
        # Reset projectiles fired counter for next round
        self.projectiles_fired = 0
        
    def get_state_info(self) -> Dict[str, Any]:
        """
        Get current game state information.
        
        Returns:
            Dict[str, Any]: A dictionary containing current game state values
        """
        return {
            "score": self.score,
            "round": self.round,
            "is_game_over": self.is_game_over,
            "tank_health": self.tank_health,
            "projectiles_fired": self.projectiles_fired
        }
        
    def increase_score(self, points: int) -> None:
        """
        Increase the player's score.
        
        Args:
            points: Number of points to add to the score
        """
        self.score += points
        
    def take_damage(self, damage: int) -> None:
        """
        Reduce tank health when taking damage.
        
        Args:
            damage: Amount of damage to apply to tank health
        """
        self.tank_health -= damage
        if self.tank_health <= 0:
            self.tank_health = 0
            self.is_game_over = True
            
    def reset_round(self) -> None:
        """
        Reset round-specific state variables.
        """
        self.round = 1
        self.projectiles_fired = 0
        self.tank_health = 100
        self.is_game_over = False