"""
Collision detection module for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection in the game.
    
    Provides methods to check collisions between the snake and various game elements.
    """

    def __init__(self, grid_width: int = 800, grid_height: int = 600, 
                 cell_size: int = 10):
        """
        Initialize collision detector with game grid dimensions.
        
        Args:
            grid_width: Width of the game grid in pixels
            grid_height: Height of the game grid in pixels
            cell_size: Size of each grid cell in pixels
        """
        self._grid_width: int = grid_width
        self._grid_height: int = grid_height
        self._cell_size: int = cell_size
    
    def check_wall_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The snake object to check
            
        Returns:
            True if the snake's head hits a wall, False otherwise
        """
        head_x, head_y = snake.head
        
        # Check if head is outside the game grid boundaries
        return (head_x < 0 or head_x >= self._grid_width or 
                head_y < 0 or head_y >= self._grid_height)
    
    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The snake object to check
            
        Returns:
            True if the snake collides with itself, False otherwise
        """
        return snake.is_self_colliding()
    
    def check_food_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake has eaten the food.
        
        Args:
            snake: The snake object to check
            food: The food object to check
            
        Returns:
            True if the snake's head is at the same position as the food, False otherwise
        """
        return snake.head == food.position