"""
Game orchestration module for the Python Snake Game.

This module handles the overall game lifecycle, including initializing
game components, running the main game loop, and managing game states.
"""

from typing import Tuple, Optional
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Orchestrates the overall game flow and manages game components."""
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15):
        """
        Initialize the game with default settings.
        
        Args:
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._snake = Snake()
        self._food = Food(grid_width, grid_height)
        self._game_over = False
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            str: Game completion status message.
        """
        # In a real implementation, this would contain the main game loop
        # For now, we'll simulate a simple game flow
        
        # Move the snake
        self._snake.move((1, 0))  # Move right
        
        # Check for collisions
        if Collision.check_self_collision(self._snake):
            self._game_over = True
            return "Game over: Snake collided with itself"
            
        # Check if snake ate food
        if Collision.check_collision(self._snake, self._food):
            self._snake.grow()
            self._food.generate_food()
            
        # Continue game
        return "Game running successfully"
        
    def get_game_state(self) -> dict:
        """
        Get the current state of the game.
        
        Returns:
            dict: Dictionary containing game state information.
        """
        return {
            "snake_segments": self._snake.segments,
            "food_position": self._food.position,
            "game_over": self._game_over
        }
        
    def reset_game(self) -> str:
        """
        Reset the game to its initial state.
        
        Returns:
            str: Reset status message.
        """
        self._snake.reset()
        self._food.reset()
        self._game_over = False
        return "Game reset successfully"