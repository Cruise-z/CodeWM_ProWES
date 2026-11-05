"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake and various game elements.
"""

from typing import List, Tuple
from .snake import Snake
from .food import Food


class Collision:
    """Handles collision detection for the snake game."""
    
    @staticmethod
    def check_collision(snake: Snake, food: Food, grid_width: int, grid_height: int) -> bool:
        """
        Check if the snake has collided with the food, itself, or the boundaries.
        
        Args:
            snake: The snake object to check collisions for.
            food: The food object to check collision with.
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
            
        Returns:
            bool: True if a collision occurred, False otherwise.
        """
        # Check if snake head hits the food
        if snake.head == food.position:
            return True
            
        # Check if snake head hits the boundaries
        head_x, head_y = snake.head
        if head_x < 0 or head_x >= grid_width or head_y < 0 or head_y >= grid_height:
            return True
            
        # Check if snake head collides with its own body
        if snake.head in snake.segments[1:]:
            return True
            
        return False
    
    @staticmethod
    def check_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The snake object to check collision for.
            food: The food object to check collision with.
            
        Returns:
            bool: True if snake head collides with food, False otherwise.
        """
        return snake.head == food.position
    
    @staticmethod
    def check_boundary_collision(snake: Snake, grid_width: int, grid_height: int) -> bool:
        """
        Check if the snake head has hit the game boundaries.
        
        Args:
            snake: The snake object to check collision for.
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
            
        Returns:
            bool: True if snake head hits boundary, False otherwise.
        """
        head_x, head_y = snake.head
        return head_x < 0 or head_x >= grid_width or head_y < 0 or head_y >= grid_height
    
    @staticmethod
    def check_self_collision(snake: Snake) -> bool:
        """
        Check if the snake head has collided with its own body.
        
        Args:
            snake: The snake object to check collision for.
            
        Returns:
            bool: True if snake head collides with its body, False otherwise.
        """
        return snake.head in snake.segments[1:]