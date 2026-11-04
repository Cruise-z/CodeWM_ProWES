"""
Game state update module for the tank battle game.

This module implements the State class which handles updating the game state
based on events and interactions during the game.
"""

from typing import Dict, Any


class State:
    """Manages the overall game state and updates it based on game events."""
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up default game state values including scores, round information,
        and game status flags.
        """
        self._game_state = {
            'score': 0,
            'round': 1,
            'is_game_over': False,
            'winner': None
        }
    
    def update(self) -> None:
        """
        Update the game state based on current game conditions.
        
        This method would typically be called each frame or game tick to
        synchronize the game state with the current game situation.
        """
        # In a real implementation, this would update the game state
        # based on various factors like scores, player actions, etc.
        # For now, we'll just ensure the state remains consistent
        self._ensure_valid_state()
    
    def _ensure_valid_state(self) -> None:
        """
        Ensure the game state remains valid and consistent.
        
        This internal method validates that all state values are within
        acceptable ranges and types.
        """
        # Ensure score is a non-negative integer
        if not isinstance(self._game_state['score'], int) or self._game_state['score'] < 0:
            self._game_state['score'] = 0
        
        # Ensure round is a positive integer
        if not isinstance(self._game_state['round'], int) or self._game_state['round'] <= 0:
            self._game_state['round'] = 1
        
        # Ensure game over flag is a boolean
        if not isinstance(self._game_state['is_game_over'], bool):
            self._game_state['is_game_over'] = False
        
        # Ensure winner is either None or a string
        if self._game_state['winner'] is not None and not isinstance(self._game_state['winner'], str):
            self._game_state['winner'] = None
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            A dictionary containing the current game state values.
        """
        return self._game_state.copy()
    
    def set_state(self, state: Dict[str, Any]) -> None:
        """
        Set the game state to the provided values.
        
        Args:
            state: A dictionary containing game state values to set.
        """
        self._game_state.update(state)
        self._ensure_valid_state()
    
    def increment_score(self, points: int) -> None:
        """
        Increment the game score by the specified amount.
        
        Args:
            points: The number of points to add to the score.
        """
        if isinstance(points, int) and points > 0:
            self._game_state['score'] += points
    
    def next_round(self) -> None:
        """
        Advance to the next game round.
        """
        if isinstance(self._game_state['round'], int):
            self._game_state['round'] += 1
    
    def end_game(self, winner: str = None) -> None:
        """
        End the current game.
        
        Args:
            winner: Optional name of the winning player/team.
        """
        self._game_state['is_game_over'] = True
        self._game_state['winner'] = winner