"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision
detection between the snake, food, and game boundaries.
"""

from typing import Tuple, List
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection in the snake game.
    
    This class provides methods to check various types of collisions
    including snake-wall, snake-self, and snake-food collisions.
    """
    
    def __init__(self, grid_width: int, grid_height: int):
        """
        Initialize collision detector with game grid dimensions.
        
        Args:
            grid_width: Width of the game grid
            grid_height: Height of the game grid
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
    
    def check_collision_with_wall(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with the game boundary.
        
        Args:
            snake: The snake object to check
            
        Returns:
            True if snake head hits the wall, False otherwise
        """
        head_x, head_y = snake.get_position()
        
        # Check if head position is outside grid boundaries
        if (head_x < 0 or head_x >= self._grid_width or 
            head_y < 0 or head_y >= self._grid_height):
            return True
            
        return False
    
    def check_collision_with_self(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The snake object to check
            
        Returns:
            True if snake head collides with its own body, False otherwise
        """
        return snake.check_collision_with_self()
    
    def check_collision_with_food(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake head has collided with the food.
        
        Args:
            snake: The snake object to check
            food: The food object to check
            
        Returns:
            True if snake head is at the same position as food, False otherwise
        """
        snake_head = snake.get_position()
        food_position = food.get_position()
        
        return snake_head == food_position