"""
Game state management module for the tank battle game.

This module implements the logic for updating and managing the game state.
"""

from typing import Dict, Any


class State:
    """
    Game state class for managing the overall game state.
    
    This class handles updating and maintaining the game's state information
    such as scores, game status, and other relevant data.
    """

    def __init__(self) -> None:
        """Initialize the game state with default values."""
        self._game_data: Dict[str, Any] = {
            'score': 0,
            'health': 100,
            'level': 1,
            'game_over': False,
            'winner': None
        }

    def update(self) -> None:
        """
        Update the game state.
        
        This method should be called each frame to update the game state
        based on the current game conditions and events.
        """
        # Example state update logic
        # In a more complex implementation, this might check for win/lose conditions
        # or update scores based on game events
        
        # Placeholder for actual state update logic
        # For now, we'll just ensure the state dictionary exists
        if not self._game_data:
            self._game_data = {
                'score': 0,
                'health': 100,
                'level': 1,
                'game_over': False,
                'winner': None
            }
            
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            A dictionary containing all current game state information
        """
        return self._game_data.copy()
        
    def set_state(self, new_state: Dict[str, Any]) -> None:
        """
        Set the game state to a new value.
        
        Args:
            new_state: Dictionary containing new game state information
        """
        self._game_data.update(new_state)
        
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            Current game score
        """
        return self._game_data.get('score', 0)
        
    def add_score(self, points: int) -> None:
        """
        Add points to the current game score.
        
        Args:
            points: Number of points to add
        """
        self._game_data['score'] = self._game_data.get('score', 0) + points
        
    def get_health(self) -> int:
        """
        Get the current health value.
        
        Returns:
            Current health value
        """
        return self._game_data.get('health', 100)
        
    def set_health(self, health: int) -> None:
        """
        Set the current health value.
        
        Args:
            health: New health value
        """
        self._game_data['health'] = health
        
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if the game is over, False otherwise
        """
        return self._game_data.get('game_over', False)
        
    def set_game_over(self, game_over: bool) -> None:
        """
        Set the game over status.
        
        Args:
            game_over: True to set game as over, False otherwise
        """
        self._game_data['game_over'] = game_over
        
    def get_winner(self) -> str:
        """
        Get the winner of the game.
        
        Returns:
            Name of the winner, or None if no winner yet
        """
        return self._game_data.get('winner')
        
    def set_winner(self, winner: str) -> None:
        """
        Set the winner of the game.
        
        Args:
            winner: Name of the winning player/team
        """
        self._game_data['winner'] = winner