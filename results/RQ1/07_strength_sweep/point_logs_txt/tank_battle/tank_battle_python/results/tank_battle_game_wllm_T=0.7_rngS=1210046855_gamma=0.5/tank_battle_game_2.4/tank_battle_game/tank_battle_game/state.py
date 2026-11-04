"""
Game state management module for the tank battle game.

This module implements the logic for updating and managing the game state.
"""

from typing import Dict, Any


class State:
    """Manages the overall game state including scores, health, and game status."""
    
    def __init__(self) -> None:
        """Initialize the game state with default values."""
        self._game_over = False
        self._scores = {
            "player": 0,
            "enemy": 0
        }
        self._health = {
            "player": 100,
            "enemy": 100
        }
        self._round_number = 1
    
    def update(self) -> None:
        """Update the game state based on current conditions.
        
        This method would contain logic for updating game state variables
        such as scores, health, round numbers, and game over conditions.
        """
        # In a more complex implementation, this would update the game state
        # based on events like hits, misses, player deaths, etc.
        pass
    
    def get_state(self) -> Dict[str, Any]:
        """Get the current game state as a dictionary.
        
        Returns:
            Dict[str, Any]: A dictionary containing the current game state.
        """
        return {
            "game_over": self._game_over,
            "scores": self._scores.copy(),
            "health": self._health.copy(),
            "round_number": self._round_number
        }
    
    def set_game_over(self, game_over: bool) -> None:
        """Set the game over flag.
        
        Args:
            game_over: Boolean indicating whether the game is over.
        """
        self._game_over = game_over
    
    def add_score(self, player: str, points: int) -> None:
        """Add points to a player's score.
        
        Args:
            player: The player identifier ("player" or "enemy").
            points: The number of points to add.
        """
        if player in self._scores:
            self._scores[player] += points
    
    def reduce_health(self, player: str, damage: int) -> None:
        """Reduce a player's health.
        
        Args:
            player: The player identifier ("player" or "enemy").
            damage: The amount of damage to inflict.
        """
        if player in self._health:
            self._health[player] = max(0, self._health[player] - damage)
    
    def next_round(self) -> None:
        """Advance to the next round."""
        self._round_number += 1