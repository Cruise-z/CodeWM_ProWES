"""
Collision detection module for the Python Snake Game.

This module defines the Collision class which handles all collision
detection logic including snake-self collisions and food collisions.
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

    @staticmethod
    def check_self_collision(snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        A collision occurs when the snake's head occupies the same position
        as any of its body segments.
        
        Args:
            snake: The Snake instance to check for self-collision
            
        Returns:
            True if the snake has collided with itself, False otherwise
        """
        if not snake.segments:
            return False
            
        head = snake.head
        # Check if head position matches any body segment (excluding the head itself)
        for segment in snake.segments[1:]:
            if segment == head:
                return True
        return False

    @staticmethod
    def check_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        A collision occurs when the snake's head occupies the same position
        as the food item.
        
        Args:
            snake: The Snake instance to check for food collision
            food: The Food instance to check against
            
        Returns:
            True if the snake's head has collided with the food, False otherwise
        """
        if food.is_eaten:
            return False
            
        return snake.head == food.position

    @staticmethod
    def check_boundary_collision(snake: Snake, window_width: int, window_height: int, grid_size: int) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        A collision occurs when the snake's head moves outside the game window.
        
        Args:
            snake: The Snake instance to check for boundary collision
            window_width: The width of the game window in pixels
            window_height: The height of the game window in pixels
            grid_size: The size of each grid cell in pixels
            
        Returns:
            True if the snake has collided with a boundary, False otherwise
        """
        head_x, head_y = snake.head
        
        # Check if head is outside the window boundaries
        if (head_x < 0 or head_x >= window_width or 
            head_y < 0 or head_y >= window_height):
            return True
            
        return False