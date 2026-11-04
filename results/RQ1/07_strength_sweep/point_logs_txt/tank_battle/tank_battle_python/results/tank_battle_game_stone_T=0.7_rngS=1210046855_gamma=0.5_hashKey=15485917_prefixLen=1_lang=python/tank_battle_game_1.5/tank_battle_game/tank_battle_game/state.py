"""
Game state management module for the tank battle game.

This module implements the game state update logic, handling the progression
and management of the game's dynamic elements over time.
"""

from typing import Dict, Any


class State:
    """
    Manages the game state and updates it over time.
    
    This class encapsulates the dynamic aspects of the game including scores,
    health values, and other stateful information that changes during gameplay.
    """

    def __init__(self, initial_state: Dict[str, Any] = None) -> None:
        """
        Initialize the game state with optional initial values.
        
        Args:
            initial_state: A dictionary containing initial state values.
                           If None, initializes with default values.
        """
        if initial_state is None:
            initial_state = {}
            
        self._game_time = initial_state.get('game_time', 0)
        self._scores = initial_state.get('scores', {'player_1': 0, 'player_2': 0})
        self._health = initial_state.get('health', {'tank_1': 100, 'tank_2': 100})
        self._round_number = initial_state.get('round_number', 1)

    def update(self) -> None:
        """
        Update the game state for the current frame/tick.
        
        This method performs all necessary state updates such as:
        - Incrementing game time
        - Updating scores
        - Adjusting health values
        - Managing round progression
        
        In a more complex implementation, this would contain detailed game logic
        for state transitions and updates.
        """
        # Increment game time
        self._game_time += 1
        
        # In a real implementation, this would contain more sophisticated state update logic
        # For now, we'll just print a message to indicate state update
        print(f"Updating game state at time {self._game_time}")
        print(f"Current scores: {self._scores}")
        print(f"Current health: {self._health}")
        print(f"Current round: {self._round_number}")

    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state as a dictionary.
        
        Returns:
            A dictionary containing all current state values.
        """
        return {
            'game_time': self._game_time,
            'scores': self._scores.copy(),  # Return a copy to prevent external modification
            'health': self._health.copy(),
            'round_number': self._round_number
        }

    def set_state(self, state: Dict[str, Any]) -> None:
        """
        Set the game state from a dictionary.
        
        Args:
            state: A dictionary containing state values to update.
        """
        self._game_time = state.get('game_time', self._game_time)
        self._scores.update(state.get('scores', {}))
        self._health.update(state.get('health', {}))
        self._round_number = state.get('round_number', self._round_number)