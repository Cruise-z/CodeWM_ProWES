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
    
    This class provides methods to check various types of collisions
    such as snake-wall, snake-self, and snake-food collisions.
    """
    
    @staticmethod
    def check_wall_collision(snake: Snake, boundary_width: int, boundary_height: int) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The snake object to check.
            boundary_width: Width of the game area.
            boundary_height: Height of the game area.
            
        Returns:
            True if collision with wall occurred, False otherwise.
        """
        head_x, head_y = snake.head
        return (head_x < 0 or head_x >= boundary_width or 
                head_y < 0 or head_y >= boundary_height)
    
    @staticmethod
    def check_self_collision(snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The snake object to check.
            
        Returns:
            True if collision with self occurred, False otherwise.
        """
        # Check if head collides with any body segment (excluding head)
        for segment in snake.body[1:]:
            if segment == snake.head:
                return True
        return False
    
    @staticmethod
    def check_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake has eaten the food.
        
        Args:
            snake: The snake object to check.
            food: The food object to check against.
            
        Returns:
            True if snake head is at the same position as food, False otherwise.
        """
        return food.is_eaten(snake.head)
    
    @staticmethod
    def check_collision(snake: Snake, food: Food, boundary_width: int, boundary_height: int) -> bool:
        """
        Check all types of collisions for the snake game.
        
        Args:
            snake: The snake object to check.
            food: The food object to check against.
            boundary_width: Width of the game area.
            boundary_height: Height of the game area.
            
        Returns:
            True if any collision occurred, False otherwise.
        """
        return (Collision.check_wall_collision(snake, boundary_width, boundary_height) or
                Collision.check_self_collision(snake) or
                Collision.check_food_collision(snake, food))