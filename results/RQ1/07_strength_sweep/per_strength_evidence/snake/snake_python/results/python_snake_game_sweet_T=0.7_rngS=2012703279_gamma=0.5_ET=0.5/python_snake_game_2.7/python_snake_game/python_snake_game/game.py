"""
Game orchestration module for the Python Snake Game.

This module handles the overall game lifecycle, including initializing
game components, managing the game loop, and handling game states.
"""

from typing import Tuple, Optional
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Orchestrates the overall game flow and state management."""
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15):
        """
        Initialize the game with default parameters.
        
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
            str: Final game status message.
        """
        # In a real implementation, this would contain the main game loop
        # For this exercise, we'll simulate a simple game flow
        
        # Move snake
        self._snake.move((1, 0))  # Move right
        
        # Check for collisions
        if Collision.check_collision(self._snake, self._food, 
                                   self._grid_width, self._grid_height):
            self._game_over = True
            return "Game over: Collision detected"
        
        # Generate new food if needed (simplified logic)
        # In a full implementation, this would happen when snake eats food
        self._food.generate_food()
        
        # Check if game should continue
        if self._game_over:
            return "Game over: Snake hit something"
        else:
            return "Game running normally"
    
    @property
    def snake(self) -> Snake:
        """
        Get the snake instance.
        
        Returns:
            Snake: The game's snake instance.
        """
        return self._snake
        
    @property
    def food(self) -> Food:
        """
        Get the food instance.
        
        Returns:
            Food: The game's food instance.
        """
        return self._food
        
    def reset(self) -> str:
        """
        Reset the game state to initial conditions.
        
        Returns:
            str: Reset status message.
        """
        self._snake.reset()
        self._food.reset()
        self._game_over = False
        return "Game reset successfully"