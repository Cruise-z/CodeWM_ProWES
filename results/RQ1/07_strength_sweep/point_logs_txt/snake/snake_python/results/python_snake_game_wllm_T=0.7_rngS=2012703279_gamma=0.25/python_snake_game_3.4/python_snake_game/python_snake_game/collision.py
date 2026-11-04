"""
Collision detection module for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection in the game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay, such as snake-wall collisions,
    snake-self collisions, and snake-food collisions.
    """

    def __init__(self, grid_size: Tuple[int, int] = (20, 20), cell_size: int = 20):
        """
        Initialize the collision detector with grid parameters.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
            cell_size: The size of each cell in pixels
        """
        self._grid_size = grid_size
        self._cell_size = cell_size

    def check_collision_with_walls(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The snake object to check
            
        Returns:
            True if the snake's head has collided with the boundaries,
            False otherwise
        """
        head_x, head_y = snake.head
        
        # Check if head is outside the grid boundaries
        grid_width, grid_height = self._grid_size
        return (head_x < 0 or head_x >= grid_width or 
                head_y < 0 or head_y >= grid_height)

    def check_collision_with_self(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The snake object to check
            
        Returns:
            True if the snake has collided with itself, False otherwise
        """
        return snake.check_collision_with_self()

    def check_collision_with_food(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake has eaten the food.
        
        Args:
            snake: The snake object to check
            food: The food object to check
            
        Returns:
            True if the snake's head is at the same position as the food,
            False otherwise
        """
        return snake.head == food.position