"""
Collision detection module for the Python Snake Game.

This module defines the Collision class which handles collision
detection between the snake and food, as well as snake boundaries.
"""

from typing import Tuple, List
from .snake import Snake
from .food import Food


class Collision:
    """
    Handles collision detection in the snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay, such as snake-food collisions
    and boundary collisions.
    """

    def __init__(self, grid_size: Tuple[int, int] = (20, 20)):
        """
        Initialize the collision detector with grid size.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
        """
        self._grid_size = grid_size

    def check_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake has collided with the food.
        
        Args:
            snake: The snake instance to check collision for
            food: The food instance to check collision with
            
        Returns:
            True if the snake's head is at the same position as the food,
            False otherwise
        """
        snake_head = snake.get_head_position()
        food_position = food.get_position()
        
        return snake_head == food_position

    def check_boundary_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has hit the boundary of the grid.
        
        Args:
            snake: The snake instance to check collision for
            
        Returns:
            True if the snake's head is outside the grid boundaries,
            False otherwise
        """
        head_position = snake.get_head_position()
        head_x, head_y = head_position
        
        grid_width, grid_height = self._grid_size
        
        # Check if head position is outside grid boundaries
        return (head_x < 0 or head_x >= grid_width or 
                head_y < 0 or head_y >= grid_height)

    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The snake instance to check collision for
            
        Returns:
            True if the snake's head has collided with any of its body segments,
            False otherwise
        """
        snake_head = snake.get_head_position()
        snake_segments = snake.get_segments()
        
        # Check if head position matches any segment position (excluding head itself)
        for i, segment in enumerate(snake_segments):
            if i == 0:  # Skip head segment
                continue
            if segment == snake_head:
                return True
                
        return False