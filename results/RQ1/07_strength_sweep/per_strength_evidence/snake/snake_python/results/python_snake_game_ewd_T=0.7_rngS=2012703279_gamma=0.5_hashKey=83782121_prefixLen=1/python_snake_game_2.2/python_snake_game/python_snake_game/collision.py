"""
Collision detection module for the Python Snake Game.

This module defines the Collision class which handles collision
detection between the snake, food, and game boundaries.
"""

from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection in the snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay, such as snake-self collisions,
    food consumption, and boundary violations.
    """
    
    @staticmethod
    def check_collision(snake: Snake, food: Food, grid_size: Tuple[int, int]) -> bool:
        """
        Check if the snake has collided with itself or gone out of bounds.
        
        Args:
            snake: The snake object to check for collisions
            food: The food object for potential food collision
            grid_size: The dimensions of the game grid (width, height)
            
        Returns:
            True if a collision occurred, False otherwise
        """
        # Check if snake collides with itself
        if snake.check_collision_with_self():
            return True
            
        # Check if snake head goes out of bounds
        head = snake.get_head()
        grid_width, grid_height = grid_size
        
        if (head[0] < 0 or head[0] >= grid_width or 
            head[1] < 0 or head[1] >= grid_height):
            return True
            
        return False
    
    @staticmethod
    def check_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has eaten the food.
        
        Args:
            snake: The snake object
            food: The food object
            
        Returns:
            True if the snake head is at the same position as the food, False otherwise
        """
        return snake.get_head() == food.get_position()