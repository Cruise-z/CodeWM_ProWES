"""
Collision detection implementation for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection in the Snake Game.
    
    This class provides methods to check various types of collisions
    including snake-food, snake-boundary, and snake-self collisions.
    """
    
    def __init__(self, grid_width: int = 20, grid_height: int = 20):
        """
        Initialize the collision detector with grid dimensions.
        
        Args:
            grid_width: The width of the game grid.
            grid_height: The height of the game grid.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
    
    def check_food_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake object to check.
            food: The Food object to check against.
            
        Returns:
            True if the snake's head is at the same position as the food, False otherwise.
        """
        return snake.get_head() == food.get_position()
    
    def check_boundary_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with the game boundary.
        
        Args:
            snake: The Snake object to check.
            
        Returns:
            True if the snake's head is outside the grid boundaries, False otherwise.
        """
        head_x, head_y = snake.get_head()
        return (head_x < 0 or head_x >= self._grid_width or 
                head_y < 0 or head_y >= self._grid_height)
    
    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake object to check.
            
        Returns:
            True if the snake has collided with itself, False otherwise.
        """
        return snake.check_self_collision()
    
    def check_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check all types of collisions for the snake.
        
        Args:
            snake: The Snake object to check.
            food: The Food object to check against.
            
        Returns:
            True if any collision occurred, False otherwise.
        """
        return (self.check_boundary_collision(snake) or 
                self.check_self_collision(snake) or 
                self.check_food_collision(snake, food))