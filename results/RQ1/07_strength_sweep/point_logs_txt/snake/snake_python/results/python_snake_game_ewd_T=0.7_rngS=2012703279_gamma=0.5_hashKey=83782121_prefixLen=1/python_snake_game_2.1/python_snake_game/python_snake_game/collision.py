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
    Handles collision detection in the snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay.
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
            snake: The snake object to check collision for
            food: The food object to check collision with
            
        Returns:
            True if the snake's head is at the same position as the food, False otherwise
        """
        snake_head = snake.get_head()
        food_position = food.get_position()
        
        return snake_head == food_position
    
    def check_boundary_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The snake object to check collision for
            
        Returns:
            True if the snake's head is outside the grid boundaries, False otherwise
        """
        head_x, head_y = snake.get_head()
        grid_width, grid_height = self._grid_size
        
        return (head_x < 0 or head_x >= grid_width or 
                head_y < 0 or head_y >= grid_height)
    
    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The snake object to check collision for
            
        Returns:
            True if the snake's head has hit any of its segments, False otherwise
        """
        return snake.check_collision_with_self()
    
    def check_game_over(self, snake: Snake, food: Food) -> bool:
        """
        Check if the game is over due to any collision.
        
        Args:
            snake: The snake object to check collision for
            food: The food object to check collision with
            
        Returns:
            True if the game is over (boundary or self collision), False otherwise
        """
        return (self.check_boundary_collision(snake) or 
                self.check_self_collision(snake))