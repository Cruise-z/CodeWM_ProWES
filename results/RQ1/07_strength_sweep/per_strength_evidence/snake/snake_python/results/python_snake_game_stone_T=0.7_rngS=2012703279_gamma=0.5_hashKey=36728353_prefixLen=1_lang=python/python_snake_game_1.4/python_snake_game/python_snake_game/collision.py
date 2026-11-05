"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection logic for the Snake Game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay.
    """
    
    @staticmethod
    def check_snake_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake instance to check
            food: The Food instance to check
            
        Returns:
            True if snake head and food occupy the same position, False otherwise
        """
        if not snake.body:
            return False
            
        return snake.head == food.position
    
    @staticmethod
    def check_snake_boundary_collision(snake: Snake, bounds: Tuple[int, int]) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The Snake instance to check
            bounds: Tuple of (width, height) representing game area dimensions
            
        Returns:
            True if collision with boundaries occurred, False otherwise
        """
        if not snake.body:
            return False
            
        head = snake.head
        width, height = bounds
        
        # Check if head position is outside the boundaries
        return (head[0] < 0 or head[0] >= width or 
                head[1] < 0 or head[1] >= height)
    
    @staticmethod
    def check_snake_self_collision(snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake instance to check
            
        Returns:
            True if snake collides with itself, False otherwise
        """
        if len(snake.body) <= 1:
            return False
            
        head = snake.head
        # Check if head position matches any body segment (excluding head)
        for segment in snake.body[1:]:
            if segment == head:
                return True
                
        return False
    
    @staticmethod
    def check_collision(snake: Snake, food: Food, bounds: Tuple[int, int]) -> bool:
        """
        Check all possible collision types for the current game state.
        
        Args:
            snake: The Snake instance to check
            food: The Food instance to check
            bounds: Tuple of (width, height) representing game area dimensions
            
        Returns:
            True if any collision occurred, False otherwise
        """
        return (Collision.check_snake_boundary_collision(snake, bounds) or
                Collision.check_snake_self_collision(snake))