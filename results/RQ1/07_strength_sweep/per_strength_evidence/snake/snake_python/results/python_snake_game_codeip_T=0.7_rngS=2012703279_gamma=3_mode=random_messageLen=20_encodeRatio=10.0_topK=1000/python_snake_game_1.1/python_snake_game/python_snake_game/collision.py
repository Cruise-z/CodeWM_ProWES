"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake and various game elements.
"""

from typing import List, Tuple
from dataclasses import dataclass

from .snake import Snake
from .food import Food


@dataclass
class Position:
    """Represents a position on the game grid."""
    x: int
    y: int


class Collision:
    """Handles collision detection logic for the snake game."""
    
    @staticmethod
    def check_collision(snake: Snake, food: Food, grid_width: int = 20, grid_height: int = 20) -> bool:
        """
        Check if the snake has collided with itself or the boundaries.
        
        Args:
            snake: The snake instance to check collisions for.
            food: The food instance to check collisions against.
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
            
        Returns:
            bool: True if a collision occurred, False otherwise.
        """
        # Check if snake head hits the boundary
        head = snake.head
        if (head.x < 0 or head.x >= grid_width or 
            head.y < 0 or head.y >= grid_height):
            return True
        
        # Check if snake head collides with its own body
        body = snake.body
        if len(body) > 1:
            for segment in body[1:]:  # Skip the head
                if head == segment:
                    return True
        
        return False
    
    @staticmethod
    def check_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake has eaten the food.
        
        Args:
            snake: The snake instance.
            food: The food instance.
            
        Returns:
            bool: True if the snake head is at the same position as the food.
        """
        return food.is_eaten(snake.head)