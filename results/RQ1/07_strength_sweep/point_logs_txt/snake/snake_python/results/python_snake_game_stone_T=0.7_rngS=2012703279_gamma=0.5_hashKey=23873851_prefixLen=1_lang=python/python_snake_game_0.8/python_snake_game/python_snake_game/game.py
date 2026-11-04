"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
interaction between the snake, food, and collision detection.
"""

from typing import Tuple, List
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Orchestrates the game lifecycle and manages game state."""
    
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
        self._score = 0
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            str: Status message indicating the result of the game execution.
        """
        # In a real implementation, this would contain the main game loop
        # For now, we'll simulate a simple game flow
        try:
            # Move the snake
            self._snake.move()
            
            # Check for collisions
            if Collision.check_collision(self._snake, self._food, self._grid_width, self._grid_height):
                # Handle collision (e.g., game over or food consumption)
                if Collision.check_food_collision(self._snake, self._food):
                    # Snake ate food
                    self._snake.grow()
                    self._food.generate_food()
                    self._score += 1
                else:
                    # Snake hit something else (wall or itself)
                    return "game_over"
            
            return "success"
        except Exception as e:
            print(f"An error occurred during game execution: {e}")
            return "error"
    
    @property
    def score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: Current score.
        """
        return self._score
        
    @property
    def snake(self) -> Snake:
        """
        Get the snake instance.
        
        Returns:
            Snake: The snake instance.
        """
        return self._snake
        
    @property
    def food(self) -> Food:
        """
        Get the food instance.
        
        Returns:
            Food: The food instance.
        """
        return self._food