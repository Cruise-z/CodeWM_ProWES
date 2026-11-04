"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
from .snake import Snake
from .food import Food


class Collision:
    """
    Handles collision detection in the Snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay.
    """
    
    @staticmethod
    def check_collision_with_food(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The snake object to check collision for
            food: The food object to check collision against
            
        Returns:
            True if the snake's head is at the same position as the food,
            False otherwise
        """
        return snake.head == food.position
    
    @staticmethod
    def check_collision_with_walls(snake: Snake, screen_width: int, screen_height: int, 
                                   cell_size: int = 20) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The snake object to check collision for
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            cell_size: The size of each grid cell in pixels (default: 20)
            
        Returns:
            True if the snake's head is outside the game boundaries,
            False otherwise
        """
        head_x, head_y = snake.head
        
        # Check if head is outside the screen boundaries
        if head_x < 0 or head_x >= screen_width or head_y < 0 or head_y >= screen_height:
            return True
            
        return False
    
    @staticmethod
    def check_collision_with_self(snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The snake object to check collision for
            
        Returns:
            True if the snake's head has collided with any of its body segments,
            False otherwise
        """
        return snake.check_collision_with_self()