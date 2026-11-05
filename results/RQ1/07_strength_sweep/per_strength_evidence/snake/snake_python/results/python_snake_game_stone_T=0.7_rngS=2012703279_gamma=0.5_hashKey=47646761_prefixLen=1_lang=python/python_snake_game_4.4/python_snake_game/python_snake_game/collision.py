"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checking
between the snake and various game elements.
"""

from typing import Tuple, List
from .snake import Snake
from .food import Food


class Collision:
    """
    Handles collision detection in the snake game.
    
    This class provides methods to check for collisions between the snake
    and food, as well as between the snake and itself or the boundaries.
    """
    
    def __init__(self, grid_width: int, grid_height: int):
        """
        Initialize the collision detector with grid dimensions.
        
        Args:
            grid_width: Width of the game grid
            grid_height: Height of the game grid
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
    
    def check_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake has collided with the food.
        
        Args:
            snake: The snake object to check collision for
            food: The food object to check collision with
            
        Returns:
            True if snake head collides with food, False otherwise
        """
        return snake.head == food.position
    
    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The snake object to check collision for
            
        Returns:
            True if snake head collides with any part of its body, False otherwise
        """
        # Get all positions where collision might occur (body segments excluding head)
        collision_positions = snake.get_collision_positions()
        
        # Check if head position matches any collision position
        return snake.head in collision_positions
    
    def check_boundary_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The snake object to check collision for
            
        Returns:
            True if snake head goes out of grid bounds, False otherwise
        """
        head_x, head_y = snake.head
        
        # Check if head is outside the grid boundaries
        return (
            head_x < 0 or 
            head_x >= self._grid_width or 
            head_y < 0 or 
            head_y >= self._grid_height
        )
    
    def check_game_over(self, snake: Snake, food: Food) -> bool:
        """
        Check if the game is over due to collision.
        
        A game is over if the snake collides with itself or goes out of bounds,
        regardless of whether it ate food or not.
        
        Args:
            snake: The snake object to check collision for
            food: The food object (needed for interface consistency)
            
        Returns:
            True if game is over, False otherwise
        """
        return (
            self.check_self_collision(snake) or 
            self.check_boundary_collision(snake)
        )