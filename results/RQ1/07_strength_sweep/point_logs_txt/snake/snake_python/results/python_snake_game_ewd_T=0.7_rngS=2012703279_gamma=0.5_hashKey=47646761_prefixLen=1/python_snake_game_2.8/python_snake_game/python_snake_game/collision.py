"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision
detection between the snake, food, and game boundaries.
"""

from typing import Tuple, List
from .snake import Snake
from .food import Food


class Collision:
    """
    Handles collision detection in the snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay.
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
            True if snake has collided with wall, False otherwise
        """
        head_x, head_y = snake.get_position()
        
        # Check if head position is outside grid boundaries
        if (head_x < 0 or head_x >= self._grid_width or 
            head_y < 0 or head_y >= self._grid_height):
            return True
            
        return False
    
    def check_collision_with_food(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The snake object
            food: The food object
            
        Returns:
            True if snake head collides with food, False otherwise
        """
        snake_head = snake.get_position()
        food_position = food.get_position()
        
        return snake_head == food_position
    
    def check_collision_with_self(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The snake object to check
            
        Returns:
            True if snake has collided with itself, False otherwise
        """
        return snake.check_collision_with_self()
    
    def check_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check all possible collisions for the current game state.
        
        Args:
            snake: The snake object
            food: The food object
            
        Returns:
            True if any collision occurred, False otherwise
        """
        return (self.check_collision_with_wall(snake) or 
                self.check_collision_with_self(snake) or
                self.check_collision_with_food(snake, food))