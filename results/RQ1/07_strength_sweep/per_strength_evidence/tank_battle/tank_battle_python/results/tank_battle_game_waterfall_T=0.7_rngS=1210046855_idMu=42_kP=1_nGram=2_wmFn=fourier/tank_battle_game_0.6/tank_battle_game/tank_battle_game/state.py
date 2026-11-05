"""
Game state update module for the tank battle game.

This module implements the game state management logic,
handling updates to the overall game state based on events.
"""

from typing import Dict, Any


class State:
    """Manages the overall game state and updates it based on game events."""

    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up the initial game state with default values.
        """
        self._game_state: Dict[str, Any] = {
            'score': 0,
            'health': 100,
            'level': 1,
            'game_over': False,
            'winner': None
        }

    def update(self) -> None:
        """
        Update the game state based on current game conditions.
        
        This method would typically process events, update scores,
        check win/lose conditions, and manage game progression.
        """
        # In a more complete implementation, this would:
        # - Process recent game events
        # - Update score based on hits/misses
        # - Check for win/lose conditions
        # - Update level progression
        # - Handle game over scenarios
        
        # For now, we'll just ensure the state structure remains consistent
        pass

    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            A dictionary containing the current game state variables.
        """
        return self._game_state.copy()

    def set_state(self, state: Dict[str, Any]) -> None:
        """
        Set the game state to the provided dictionary.
        
        Args:
            state: A dictionary containing game state variables to set.
        """
        self._game_state.update(state)

    def increment_score(self, points: int) -> None:
        """
        Increment the game score by the specified amount.
        
        Args:
            points: The number of points to add to the score.
        """
        self._game_state['score'] += points

    def decrement_health(self, damage: int) -> None:
        """
        Decrement the player's health by the specified amount.
        
        Args:
            damage: The amount of damage to apply to health.
        """
        self._game_state['health'] -= damage
        if self._game_state['health'] <= 0:
            self._game_state['health'] = 0
            self._game_state['game_over'] = True

    def set_winner(self, winner: str) -> None:
        """
        Set the winner of the game.
        
        Args:
            winner: The name or identifier of the winning player/team.
        """
        self._game_state['winner'] = winner
        self._game_state['game_over'] = True

    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if the game is over, False otherwise.
        """
        return self._game_state['game_over']

    def reset(self) -> None:
        """
        Reset the game state to initial values.
        
        This method resets all game state variables to their defaults.
        """
        self._game_state = {
            'score': 0,
            'health': 100,
            'level': 1,
            'game_over': False,
            'winner': None
        }