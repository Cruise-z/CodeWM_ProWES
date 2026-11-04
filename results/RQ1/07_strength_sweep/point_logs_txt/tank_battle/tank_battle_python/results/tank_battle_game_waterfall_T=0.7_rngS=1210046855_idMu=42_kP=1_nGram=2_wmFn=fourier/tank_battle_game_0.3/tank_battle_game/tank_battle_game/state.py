"""
Game state update module for the tank battle game.

This module implements the State class which handles game state updates
and management during the game lifecycle.
"""

from typing import Dict, Any, Optional


class State:
    """Handles game state management and updates."""
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up the initial game state with default values.
        """
        self._game_data: Dict[str, Any] = {
            'score': 0,
            'health': 100,
            'level': 1,
            'game_over': False,
            'winner': None
        }
    
    def update(self, **kwargs) -> None:
        """
        Update the game state with new information.
        
        Args:
            **kwargs: Key-value pairs of state data to update
        """
        # Update the internal game data with provided values
        self._game_data.update(kwargs)
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            Dictionary containing current game state data
        """
        return self._game_data.copy()
    
    def set_score(self, score: int) -> None:
        """
        Set the player's score.
        
        Args:
            score: New score value
        """
        self._game_data['score'] = score
    
    def add_score(self, points: int) -> None:
        """
        Add points to the player's score.
        
        Args:
            points: Points to add to the current score
        """
        self._game_data['score'] += points
    
    def get_score(self) -> int:
        """
        Get the current player's score.
        
        Returns:
            Current score value
        """
        return self._game_data['score']
    
    def set_health(self, health: int) -> None:
        """
        Set the player's health.
        
        Args:
            health: New health value
        """
        self._game_data['health'] = health
    
    def reduce_health(self, damage: int) -> None:
        """
        Reduce player's health by specified amount.
        
        Args:
            damage: Amount of damage to apply
        """
        self._game_data['health'] = max(0, self._game_data['health'] - damage)
    
    def get_health(self) -> int:
        """
        Get the current player's health.
        
        Returns:
            Current health value
        """
        return self._game_data['health']
    
    def set_level(self, level: int) -> None:
        """
        Set the current game level.
        
        Args:
            level: New level number
        """
        self._game_data['level'] = level
    
    def get_level(self) -> int:
        """
        Get the current game level.
        
        Returns:
            Current level number
        """
        return self._game_data['level']
    
    def set_game_over(self, game_over: bool) -> None:
        """
        Set the game over status.
        
        Args:
            game_over: True if game is over, False otherwise
        """
        self._game_data['game_over'] = game_over
    
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if game is over, False otherwise
        """
        return self._game_data['game_over']
    
    def set_winner(self, winner: Optional[str]) -> None:
        """
        Set the game winner.
        
        Args:
            winner: Name of the winning player/team, or None if no winner
        """
        self._game_data['winner'] = winner
    
    def get_winner(self) -> Optional[str]:
        """
        Get the game winner.
        
        Returns:
            Name of the winning player/team, or None if no winner
        """
        return self._game_data['winner']