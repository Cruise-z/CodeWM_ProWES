"""
Collision detection module for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection in the game.
    
    This class provides methods to check for collisions between the snake,
    food, and game boundaries.
    """

    def __init__(self, grid_width: int = 20, grid_height: int = 20):
        """
        Initialize the Collision handler with game grid dimensions.
        
        Args:
            grid_width: The width of the game grid.
            grid_height: The height of the game grid.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height

    def check_collision(self, snake: Snake, food: Food) -> str:
        """
        Check for collisions in the game.
        
        Args:
            snake: The snake object to check collisions for.
            food: The food object to check collisions with.
            
        Returns:
            String indicating the type of collision:
            - "none": No collision occurred
            - "wall": Snake hit the wall
            - "self": Snake collided with itself
            - "food": Snake ate the food
        """
        # Get snake head position
        head = snake.head
        
        # Check wall collision
        if (head[0] < 0 or head[0] >= self._grid_width or 
            head[1] < 0 or head[1] >= self._grid_height):
            return "wall"
        
        # Check self collision (excluding head)
        body_segments = snake.get_body_segments()
        if head in body_segments:
            return "self"
        
        # Check food collision
        if head == food.position:
            return "food"
        
        return "none"