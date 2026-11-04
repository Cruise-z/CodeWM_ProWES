"""
Game state management module for the tank battle game.

This module implements the game state update logic, handling the
tracking and updating of game state information.
"""

from typing import Dict, Any, Optional


class State:
    """Manages the game state and updates it based on game events."""
    
    def __init__(self, initial_state: Optional[Dict[str, Any]] = None) -> None:
        """
        Initialize the game state manager.
        
        Args:
            initial_state: Optional initial state dictionary. If not provided,
                          initializes with default empty state.
        """
        self._state: Dict[str, Any] = initial_state if initial_state is not None else {}
    
    def update(self) -> None:
        """
        Update the game state based on current game conditions.
        
        This method should be called during each game loop iteration to
        update the internal state representation.
        """
        # In a real implementation, this would update the game state
        # based on various game events, scores, player actions, etc.
        # For now, we'll just maintain the current state
        pass
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            dict: A copy of the current game state dictionary.
        """
        return self._state.copy()
    
    def set_state(self, state: Dict[str, Any]) -> None:
        """
        Set the game state to the provided dictionary.
        
        Args:
            state: Dictionary containing the new game state.
        """
        self._state = state.copy()
    
    def increment_score(self, points: int) -> None:
        """
        Increment the game score by the specified amount.
        
        Args:
            points: Number of points to add to the score.
        """
        if 'score' not in self._state:
            self._state['score'] = 0
        self._state['score'] += points
    
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            int: Current game score, or 0 if no score has been set.
        """
        return self._state.get('score', 0)
    
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            bool: True if the game is over, False otherwise.
        """
        return self._state.get('game_over', False)
    
    def set_game_over(self, game_over: bool) -> None:
        """
        Set the game over status.
        
        Args:
            game_over: True to mark game as over, False to mark as active.
        """
        self._state['game_over'] = game_over