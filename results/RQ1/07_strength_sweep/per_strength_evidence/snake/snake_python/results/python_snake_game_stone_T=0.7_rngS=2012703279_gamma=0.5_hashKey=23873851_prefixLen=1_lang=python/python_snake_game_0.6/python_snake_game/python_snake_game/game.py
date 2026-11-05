"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
interaction between the snake, food, and collision detection.
"""

from typing import Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Orchestrates the main game logic and flow."""
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15):
        """
        Initialize the game with default or specified grid dimensions.
        
        Args:
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._snake = Snake()
        self._food = Food(grid_width, grid_height)
        self._collision = Collision(self._snake, self._food)
        self._game_over = False
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            str: Status message indicating the result of the game execution.
        """
        # In a real implementation, this would contain the main game loop
        # For now, we'll simulate a basic game flow
        if self._game_over:
            return "game_over"
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if self._collision.check_self_collision():
            self._game_over = True
            return "game_over"
            
        # Check if snake ate food
        if self._collision.check_collision():
            self._snake.grow()
            self._food.generate_food()
            
        return "success"
        
    def change_snake_direction(self, direction: Tuple[int, int]) -> str:
        """
        Change the direction of the snake.
        
        Args:
            direction: Tuple (dx, dy) representing the new direction.
            
        Returns:
            str: Status message indicating success.
        """
        return self._snake.change_direction(direction)
        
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
        
    @property
    def collision(self) -> Collision:
        """
        Get the collision detector instance.
        
        Returns:
            Collision: The collision detector instance.
        """
        return self._collision