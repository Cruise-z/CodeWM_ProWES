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
    
    def __init__(self, grid_width: int, grid_height: int):
        """
        Initialize the collision detector with game grid dimensions.
        
        Args:
            grid_width: The width of the game grid in cells
            grid_height: The height of the game grid in cells
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
    
    def check_wall_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The Snake object to check for wall collision
            
        Returns:
            True if the snake's head has collided with any boundary,
            False otherwise
        """
        head_x, head_y = snake.get_head()
        
        # Check if head is outside the grid boundaries
        if (head_x < 0 or head_x >= self._grid_width or 
            head_y < 0 or head_y >= self._grid_height):
            return True
            
        return False
    
    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake object to check for self collision
            
        Returns:
            True if the snake has collided with itself, False otherwise
        """
        return snake.check_collision_with_self()
    
    def check_food_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake has eaten the food.
        
        Args:
            snake: The Snake object to check for food collision
            food: The Food object to check for collision
            
        Returns:
            True if the snake's head is at the same position as the food,
            False otherwise
        """
        if food.is_eaten():
            return False
            
        return snake.get_head() == food.get_position()