"""
Game state update module for the tank battle game.

This module implements the State class which handles game state updates
and management during the battle.
"""

from typing import Dict, Any, Optional


class State:
    """Manages the overall game state including scores, rounds, and game status."""
    
    def __init__(self, score: int = 0, round_number: int = 1, 
                 game_over: bool = False) -> None:
        """
        Initialize the game state.
        
        Args:
            score: Current game score
            round_number: Current round number
            game_over: Flag indicating if the game is over
        """
        self.score = score
        self.round_number = round_number
        self.game_over = game_over
    
    def update(self, action: Optional[str] = None, 
               params: Optional[Dict[str, Any]] = None) -> None:
        """
        Update the game state based on actions or events.
        
        Args:
            action: Type of action that triggered the update
            params: Additional parameters for the state update
        """
        if action is None:
            return
            
        if action == "hit_target":
            # Increase score when target is hit
            self.score += 10
            
        elif action == "new_round":
            # Advance to next round
            self.round_number += 1
            
        elif action == "game_over":
            # End the game
            self.game_over = True
            
        elif action == "reset":
            # Reset game state
            self.__init__()
            
        # Handle additional parameters if provided
        if params:
            for key, value in params.items():
                if hasattr(self, key):
                    setattr(self, key, value)
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state as a dictionary.
        
        Returns:
            Dictionary containing current game state information
        """
        return {
            "score": self.score,
            "round_number": self.round_number,
            "game_over": self.game_over
        }
    
    def is_game_over(self) -> bool:
        """
        Check if the game has ended.
        
        Returns:
            True if game is over, False otherwise
        """
        return self.game_over
    
    def reset(self) -> None:
        """
        Reset the game state to initial values.
        """
        self.__init__()