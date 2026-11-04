"""
Game state update module for the tank battle game.

This module implements the State class which handles updating the game state
based on events and conditions during gameplay.
"""

from typing import Dict, Any, Optional


class State:
    """Handles game state updates and management."""

    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up the initial game state with default values.
        """
        self._game_state: Dict[str, Any] = {
            'score': 0,
            'lives': 3,
            'level': 1,
            'game_over': False,
            'winner': None
        }

    def update(self) -> None:
        """
        Update the game state based on current conditions.
        
        This method processes any changes to the game state such as
        score updates, life reductions, level progression, or game end conditions.
        """
        # In a more complex implementation, this would check for win/lose conditions
        # and update scores/lives accordingly. For now, we'll leave it as a placeholder.
        pass

    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            Dict[str, Any]: Current game state dictionary
        """
        return self._game_state.copy()

    def set_state(self, new_state: Dict[str, Any]) -> None:
        """
        Set the game state to a new value.
        
        Args:
            new_state: New game state dictionary to replace current state
        """
        self._game_state = new_state.copy()

    def increment_score(self, points: int) -> None:
        """
        Increment the game score by specified points.
        
        Args:
            points: Number of points to add to the score
        """
        self._game_state['score'] += points

    def decrement_lives(self) -> None:
        """
        Decrement the number of lives remaining.
        """
        if self._game_state['lives'] > 0:
            self._game_state['lives'] -= 1
            
        # Check if game over condition is met
        if self._game_state['lives'] <= 0:
            self._game_state['game_over'] = True
            self._game_state['winner'] = 'enemy'

    def advance_level(self) -> None:
        """
        Advance to the next game level.
        """
        self._game_state['level'] += 1

    def reset_game(self) -> None:
        """
        Reset the game state to initial values.
        """
        self._game_state = {
            'score': 0,
            'lives': 3,
            'level': 1,
            'game_over': False,
            'winner': None
        }

    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            bool: True if game is over, False otherwise
        """
        return self._game_state['game_over']

    def get_winner(self) -> Optional[str]:
        """
        Get the winner of the game.
        
        Returns:
            Optional[str]: Winner of the game, or None if no winner yet
        """
        return self._game_state['winner']