"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
from dataclasses import dataclass

from .snake import Snake
from .food import Food


@dataclass
class Position:
    """Represents a position on the game grid."""
    x: int
    y: int


class Collision:
    """Collision detection logic for snake game elements."""
    
    def __init__(self, grid_width: int = 20, grid_height: int = 20):
        """
        Initialize collision detector with game grid dimensions.
        
        Args:
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
    
    def check_collision(self, snake: Snake, food: Food) -> Tuple[bool, bool]:
        """
        Check for collisions between snake and food, and snake and boundaries.
        
        Args:
            snake: The snake object to check collisions for.
            food: The food object to check collisions against.
            
        Returns:
            Tuple[bool, bool]: 
            - First boolean indicates if snake collided with itself.
            - Second boolean indicates if snake collided with boundary.
        """
        # Check if snake head hits itself
        head = snake.head
        body = snake.body
        
        # Check if head collides with any body segment (excluding head itself)
        self_collision = any(segment == head for i, segment in enumerate(body) if i > 0)
        
        # Check if snake hits boundary
        boundary_collision = (
            head.x < 0 or 
            head.x >= self._grid_width or 
            head.y < 0 or 
            head.y >= self._grid_height
        )
        
        # Check if snake eats food
        food_collision = head == food.position
        
        return (self_collision, boundary_collision)