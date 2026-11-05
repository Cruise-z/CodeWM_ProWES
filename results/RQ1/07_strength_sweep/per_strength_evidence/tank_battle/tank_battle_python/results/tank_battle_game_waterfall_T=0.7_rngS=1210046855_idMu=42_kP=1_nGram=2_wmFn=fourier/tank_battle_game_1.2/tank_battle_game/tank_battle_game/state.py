"""
Game state management module for the tank battle game.

This module implements the State class which handles game state updates
including tracking scores, health, and game progress.
"""

from typing import Dict, Any


class State:
    """Manages the overall game state including scores, health, and progress."""
    
    def __init__(self) -> None:
        """
        Initialize the game state with default values.
        
        Sets up initial game state variables like scores, health, and game status.
        """
        self.scores: Dict[str, int] = {"player": 0, "enemy": 0}
        self.health: Dict[str, int] = {"player": 100, "enemy": 100}
        self.game_over: bool = False
        self.winner: str = ""
        self.round_number: int = 1
    
    def update_score(self, player: str, points: int) -> None:
        """
        Update the score for a specific player.
        
        Args:
            player (str): The player identifier ("player" or "enemy")
            points (int): Points to add to the player's score
        """
        if player in self.scores:
            self.scores[player] += points
    
    def update_health(self, player: str, damage: int) -> None:
        """
        Update the health for a specific player.
        
        Args:
            player (str): The player identifier ("player" or "enemy")
            damage (int): Damage to apply to the player's health
        """
        if player in self.health:
            self.health[player] = max(0, self.health[player] - damage)
            
            # Check if player is defeated
            if self.health[player] <= 0:
                self.game_over = True
                self.winner = "enemy" if player == "player" else "player"
    
    def next_round(self) -> None:
        """
        Advance to the next round of the game.
        
        Resets round-specific state and increments the round counter.
        """
        self.round_number += 1
        # Reset scores for next round (optional behavior)
        # self.scores = {"player": 0, "enemy": 0}
    
    def reset_game(self) -> None:
        """
        Reset the entire game state to initial values.
        
        Clears all scores, resets health, and marks game as not over.
        """
        self.scores = {"player": 0, "enemy": 0}
        self.health = {"player": 100, "enemy": 100}
        self.game_over = False
        self.winner = ""
        self.round_number = 1
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state as a dictionary.
        
        Returns:
            Dict[str, Any]: Current game state information
        """
        return {
            "scores": self.scores.copy(),
            "health": self.health.copy(),
            "game_over": self.game_over,
            "winner": self.winner,
            "round_number": self.round_number
        }
    
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            bool: True if the game is over, False otherwise
        """
        return self.game_over
    
    def get_winner(self) -> str:
        """
        Get the winner of the game.
        
        Returns:
            str: The winner identifier or empty string if no winner yet
        """
        return self.winner