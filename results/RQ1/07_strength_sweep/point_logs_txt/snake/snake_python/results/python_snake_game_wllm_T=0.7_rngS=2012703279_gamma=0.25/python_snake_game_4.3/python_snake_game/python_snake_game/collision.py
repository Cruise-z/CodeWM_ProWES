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
    
    This class provides methods to check collisions between the snake,
    food, and game boundaries.
    """

    def __init__(self, grid_size: Tuple[int, int] = (20, 20), cell_size: int = 20):
        """
        Initialize the collision detector with grid size and cell size.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
            cell_size: The size of each cell in pixels
        """
        self._grid_size = grid_size
        self._cell_size = cell_size

    def check_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake has collided with the food.
        
        Args:
            snake: The snake object to check collision for
            food: The food object to check collision with
            
        Returns:
            True if the snake's head collides with the food, False otherwise
        """
        return snake.head == food.position

    def check_wall_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with the game boundary walls.
        
        Args:
            snake: The snake object to check collision for
            
        Returns:
            True if the snake's head is outside the game grid boundaries,
            False otherwise
        """
        head_x, head_y = snake.head
        grid_width, grid_height = self._grid_size
        
        return (head_x < 0 or head_x >= grid_width or 
                head_y < 0 or head_y >= grid_height)

    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The snake object to check collision for
            
        Returns:
            True if the snake's head collides with any of its body segments,
            False otherwise
        """
        return snake.check_collision_with_self()