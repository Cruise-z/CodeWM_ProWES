"""
Game state update module for the tank battle game.

This module implements the logic for updating the game state during each frame.
"""

from typing import Dict, Any


class State:
    """Manages the overall game state and updates it accordingly."""
    
    def __init__(self) -> None:
        """Initialize the game state manager."""
        self._game_data: Dict[str, Any] = {
            'score': 0,
            'level': 1,
            'lives': 3,
            'game_over': False,
            'winner': None
        }
    
    def update(self) -> None:
        """Update the game state based on current conditions.
        
        This method would typically handle scoring, level progression,
        win/lose conditions, and other state changes that occur each frame.
        """
        # In a more complex implementation, this would contain logic for:
        # - Updating scores
        # - Checking win/lose conditions
        # - Managing game progression
        # - Handling power-ups or special events
        
        # For now, we'll keep it simple and just ensure the state remains consistent
        if self._game_data['lives'] <= 0:
            self._game_data['game_over'] = True
            self._game_data['winner'] = None
        elif self._game_data['score'] >= 1000:
            self._game_data['winner'] = 'player'
    
    def get_state(self) -> Dict[str, Any]:
        """Get the current game state.
        
        Returns:
            A dictionary containing all game state information.
        """
        return self._game_data.copy()
    
    def set_state(self, state: Dict[str, Any]) -> None:
        """Set the game state to the provided values.
        
        Args:
            state: A dictionary containing game state information to set.
        """
        self._game_data.update(state)
    
    def increment_score(self, points: int) -> None:
        """Increment the player's score.
        
        Args:
            points: Number of points to add to the score.
        """
        self._game_data['score'] += points
    
    def decrement_lives(self) -> None:
        """Decrement the player's lives by one."""
        self._game_data['lives'] -= 1
    
    def get_score(self) -> int:
        """Get the current player score.
        
        Returns:
            The current score.
        """
        return self._game_data['score']
    
    def get_lives(self) -> int:
        """Get the number of remaining lives.
        
        Returns:
            The number of lives remaining.
        """
        return self._game_data['lives']
    
    def is_game_over(self) -> bool:
        """Check if the game is over.
        
        Returns:
            True if the game is over, False otherwise.
        """
        return self._game_data['game_over']
    
    def get_winner(self) -> str:
        """Get the winner of the game.
        
        Returns:
            The winner ('player' or None if no winner yet).
        """
        return self._game_data['winner']