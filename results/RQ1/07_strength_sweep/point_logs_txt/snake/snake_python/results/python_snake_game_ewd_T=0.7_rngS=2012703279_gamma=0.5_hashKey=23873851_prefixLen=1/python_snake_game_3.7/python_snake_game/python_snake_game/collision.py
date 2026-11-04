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
    Handles collision detection in the Snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay, such as wall collisions, self-collisions,
    and food consumption.
    """
    
    def __init__(self, grid_width: int, grid_height: int):
        """
        Initialize the Collision handler with game boundaries.
        
        Args:
            grid_width: Width of the game grid in cells
            grid_height: Height of the game grid in cells
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
    
    def check_wall_collision(self, head_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with any wall.
        
        Args:
            head_position: (x, y) tuple representing the snake's head position
            
        Returns:
            bool: True if collision with wall occurred, False otherwise
        """
        x, y = head_position
        return (x < 0 or x >= self._grid_width or 
                y < 0 or y >= self._grid_height)
    
    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: Snake instance to check for self-collision
            
        Returns:
            bool: True if collision with self occurred, False otherwise
        """
        # Get the snake's head position
        head = snake.head
        
        # Check if head collides with any other segment
        segments = snake.segments
        for i, segment in enumerate(segments):
            if segment == head and i != 0:  # Skip the head itself
                return True
        return False
    
    def check_food_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: Snake instance to check for food collision
            food: Food instance to check against
            
        Returns:
            bool: True if collision with food occurred, False otherwise
        """
        return snake.head == food.position