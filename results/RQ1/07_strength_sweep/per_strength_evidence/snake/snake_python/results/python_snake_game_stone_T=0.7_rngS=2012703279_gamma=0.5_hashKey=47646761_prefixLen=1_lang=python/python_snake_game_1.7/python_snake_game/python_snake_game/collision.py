"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection in the Snake game.
    
    This class provides methods to check various types of collisions
    including snake-wall collisions, snake-self collisions, and snake-food collisions.
    """
    
    def __init__(self, grid_width: int = 640, grid_height: int = 480, 
                 cell_size: int = 10):
        """
        Initialize the collision detector with game grid parameters.
        
        Args:
            grid_width: The width of the game grid in pixels
            grid_height: The height of the game grid in pixels
            cell_size: The size of each grid cell in pixels
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._cell_size = cell_size
    
    def check_wall_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The Snake instance to check for wall collision
            
        Returns:
            True if the snake's head has collided with any boundary, False otherwise
        """
        head_x, head_y = snake.head
        
        # Check if head is outside the grid boundaries
        if (head_x < 0 or head_x >= self._grid_width or 
            head_y < 0 or head_y >= self._grid_height):
            return True
        
        return False
    
    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake instance to check for self collision
            
        Returns:
            True if the snake has collided with itself, False otherwise
        """
        return snake.check_collision_with_self()
    
    def check_food_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake instance to check for food collision
            food: The Food instance to check for collision
            
        Returns:
            True if the snake's head has collided with the food, False otherwise
        """
        if food.is_eaten:
            return False
            
        return snake.head == food.position