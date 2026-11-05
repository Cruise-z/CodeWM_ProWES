"""
Game state management module for the tank battle game.

This module implements the game state update logic, handling the progression
of game states such as score, health, and game status.
"""

from typing import Dict, Any, Optional


class State:
    """Manages the overall game state and updates it based on game events."""
    
    def __init__(self, initial_score: int = 0, initial_health: int = 100) -> None:
        """
        Initialize the game state with default values.
        
        Args:
            initial_score: The starting score for the game (default: 0)
            initial_health: The starting health for the player (default: 100)
        """
        self._score = initial_score
        self._health = initial_health
        self._game_status = "running"  # Possible values: "running", "paused", "game_over"
        self._round_number = 1
    
    def update(self) -> None:
        """
        Update the game state based on current game conditions.
        
        This method should be called regularly to update the game state
        based on events like collisions, scoring, or health changes.
        """
        # In a real implementation, this would:
        # - Update scores based on hits/misses
        # - Adjust health based on damage taken
        # - Check win/lose conditions
        # - Update round information
        pass
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state as a dictionary.
        
        Returns:
            Dict containing the current game state information.
        """
        return {
            "score": self._score,
            "health": self._health,
            "game_status": self._game_status,
            "round_number": self._round_number
        }
    
    def set_score(self, score: int) -> None:
        """
        Set the current score.
        
        Args:
            score: The new score value
        """
        self._score = score
    
    def add_score(self, points: int) -> None:
        """
        Add points to the current score.
        
        Args:
            points: The number of points to add
        """
        self._score += points
    
    def set_health(self, health: int) -> None:
        """
        Set the current health.
        
        Args:
            health: The new health value
        """
        self._health = health
    
    def reduce_health(self, damage: int) -> None:
        """
        Reduce health by the specified amount.
        
        Args:
            damage: The amount of damage to apply
        """
        self._health -= damage
        if self._health < 0:
            self._health = 0
    
    def get_health(self) -> int:
        """
        Get the current health value.
        
        Returns:
            The current health value
        """
        return self._health
    
    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            The current score
        """
        return self._score
    
    def set_game_status(self, status: str) -> None:
        """
        Set the game status.
        
        Args:
            status: The new game status ("running", "paused", "game_over")
        """
        self._game_status = status
    
    def get_game_status(self) -> str:
        """
        Get the current game status.
        
        Returns:
            The current game status
        """
        return self._game_status
    
    def next_round(self) -> None:
        """
        Advance to the next round.
        """
        self._round_number += 1
    
    def get_round_number(self) -> int:
        """
        Get the current round number.
        
        Returns:
            The current round number
        """
        return self._round_number