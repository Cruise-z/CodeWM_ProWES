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
    such as snake-food collision and snake-boundary/self-collision.
    """
    
    @staticmethod
    def check_snake_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake instance to check.
            food: The Food instance to check against.
            
        Returns:
            True if snake head and food position match, False otherwise.
        """
        return snake.head == food.position
    
    @staticmethod
    def check_snake_boundary_collision(snake: Snake, boundary_width: int, boundary_height: int) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The Snake instance to check.
            boundary_width: Width of the game area.
            boundary_height: Height of the game area.
            
        Returns:
            True if collision with boundary occurred, False otherwise.
        """
        head_x, head_y = snake.head
        return (head_x < 0 or head_x >= boundary_width or 
                head_y < 0 or head_y >= boundary_height)
    
    @staticmethod
    def check_snake_self_collision(snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake instance to check.
            
        Returns:
            True if collision with self occurred, False otherwise.
        """
        # Check if head collides with any body segment (excluding head itself)
        for segment in snake.body[1:]:
            if segment == snake.head:
                return True
        return False
    
    @staticmethod
    def check_collision(snake: Snake, food: Food, boundary_width: int, boundary_height: int) -> bool:
        """
        Comprehensive collision check for the snake.
        
        This method checks all possible collision scenarios:
        - Boundary collision
        - Self collision
        - Food collision (this would typically be handled separately)
        
        Args:
            snake: The Snake instance to check.
            food: The Food instance to check against.
            boundary_width: Width of the game area.
            boundary_height: Height of the game area.
            
        Returns:
            True if any collision occurred, False otherwise.
        """
        # Check boundary collision
        if Collision.check_snake_boundary_collision(snake, boundary_width, boundary_height):
            return True
            
        # Check self collision
        if Collision.check_snake_self_collision(snake):
            return True
            
        return False