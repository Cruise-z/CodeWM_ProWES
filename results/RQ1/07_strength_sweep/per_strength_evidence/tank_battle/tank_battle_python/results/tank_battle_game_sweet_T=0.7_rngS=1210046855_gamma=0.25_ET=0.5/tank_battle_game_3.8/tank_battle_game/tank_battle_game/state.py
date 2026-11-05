"""
Game state management module for the tank battle game.

This module implements the game state update logic, handling the progression
of game state during each frame/tick of the game loop.
"""

from typing import Dict, Any


class State:
    """
    Manages the overall game state and its updates.
    
    This class encapsulates the game's state information and provides
    methods to update and manage the state during gameplay.
    """
    
    def __init__(self) -> None:
        """
        Initialize the game state with default values.
        
        Sets up the initial game state with default parameters.
        """
        self._game_time = 0.0
        self._score = 0
        self._is_game_over = False
        self._game_data = {}
    
    def update(self) -> None:
        """
        Update the game state for the current frame/tick.
        
        This method handles all state transitions and updates that occur
        during each iteration of the game loop, such as time progression,
        score updates, and game over conditions.
        """
        # Increment game time
        self._game_time += 1.0
        
        # Update score (example logic)
        self._score += 10
        
        # Example condition for game over
        if self._game_time > 1000.0:
            self._is_game_over = True
        
        # Update game data dictionary
        self._game_data['time'] = self._game_time
        self._game_data['score'] = self._score
        self._game_data['game_over'] = self._is_game_over
    
    def get_state(self) -> Dict[str, Any]:
        """
        Retrieve the current game state.
        
        Returns:
            Dict[str, Any]: A dictionary containing all current game state information.
        """
        return {
            'time': self._game_time,
            'score': self._score,
            'game_over': self._is_game_over,
            'data': self._game_data.copy()
        }
    
    def reset(self) -> None:
        """
        Reset the game state to initial values.
        
        This method resets all game state variables to their default values,
        effectively restarting the game state.
        """
        self._game_time = 0.0
        self._score = 0
        self._is_game_over = False
        self._game_data.clear()