"""
Collision detection implementation for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection in the Snake Game.
    
    This class provides methods to check collisions between the snake,
    food, and game boundaries.
    """
    
    @staticmethod
    def check_collision(snake: Snake, food: Food, 
                       boundary_width: int, boundary_height: int) -> bool:
        """
        Check if the snake has collided with itself or boundaries.
        
        Args:
            snake: The Snake object to check for collisions.
            food: The Food object for potential snake-food collision.
            boundary_width: Width of the game area.
            boundary_height: Height of the game area.
            
        Returns:
            True if collision occurred, False otherwise.
        """
        # Check boundary collision
        head_x, head_y = snake.head
        if (head_x < 0 or head_x >= boundary_width or 
            head_y < 0 or head_y >= boundary_height):
            return True
            
        # Check self collision (skip head)
        for segment in snake.body[1:]:
            if segment == snake.head:
                return True
                
        return False
    
    @staticmethod
    def check_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake object to check for food collision.
            food: The Food object to check for collision.
            
        Returns:
            True if snake head collides with food, False otherwise.
        """
        return snake.head == food.position