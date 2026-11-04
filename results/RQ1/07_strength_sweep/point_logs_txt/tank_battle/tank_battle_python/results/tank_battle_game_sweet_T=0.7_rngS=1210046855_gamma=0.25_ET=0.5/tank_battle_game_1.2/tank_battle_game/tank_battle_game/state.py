"""
Game state update module for the tank battle game.

This module implements the State class which handles updating the game state
based on events and conditions during gameplay.
"""

from typing import Dict, Any


class State:
    """Manages the game state updates and tracking."""

    def __init__(self) -> None:
        """
        Initialize the game state.
        
        Sets up the initial state of the game including score, health, and game status.
        """
        self._game_data = {
            'score': 0,
            'health': 100,
            'game_over': False,
            'winner': None
        }

    def update(self, event: str = "", data: Dict[str, Any] = None) -> None:
        """
        Update the game state based on events and data.
        
        Args:
            event: The type of event that occurred (e.g., 'hit', 'miss', 'game_over').
            data: Additional data related to the event (e.g., damage amount, winner).
        """
        if data is None:
            data = {}
            
        # Handle different types of events
        if event == "hit":
            # Decrease health when hit
            self._game_data['health'] -= data.get('damage', 10)
            
            # Check if game over condition is met
            if self._game_data['health'] <= 0:
                self._game_data['game_over'] = True
                self._game_data['winner'] = data.get('winner', 'enemy')
                
        elif event == "miss":
            # Increase score for missed shots
            self._game_data['score'] += data.get('points', 5)
            
        elif event == "game_over":
            # Set game over flag
            self._game_data['game_over'] = True
            self._game_data['winner'] = data.get('winner', 'none')
            
        elif event == "reset":
            # Reset game state
            self._game_data = {
                'score': 0,
                'health': 100,
                'game_over': False,
                'winner': None
            }
            
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            Dict[str, Any]: A dictionary containing the current game state values.
        """
        return self._game_data.copy()
        
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            bool: True if the game is over, False otherwise.
        """
        return self._game_data['game_over']
        
    def get_winner(self) -> str:
        """
        Get the winner of the game.
        
        Returns:
            str: The winner of the game, or 'none' if no winner yet.
        """
        return self._game_data['winner'] if self._game_data['winner'] else 'none'