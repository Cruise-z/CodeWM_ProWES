"""
Collision detection implementation for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection in the Snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay, such as snake-self collision,
    food collection, and boundary violations.
    """

    def __init__(self, grid_size: Tuple[int, int] = (20, 20)) -> None:
        """
        Initialize the Collision handler with grid dimensions.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
        """
        self._grid_size = grid_size
    
    def check_collision(self, snake_head: Tuple[int, int], 
                       snake_segments: List[Tuple[int, int]], 
                       food_position: Tuple[int, int]) -> dict:
        """
        Check all relevant collisions for the current game state.
        
        Args:
            snake_head: Position of the snake's head (x, y)
            snake_segments: List of all snake segments (x, y)
            food_position: Position of the food (x, y)
            
        Returns:
            Dictionary containing collision status for different scenarios:
            - head_collision: Boolean indicating head collision with body
            - food_collision: Boolean indicating food collection
            - boundary_collision: Boolean indicating boundary violation
        """
        # Check if snake head collides with its own body
        head_collision = snake_head in snake_segments[1:]
        
        # Check if snake head collides with food
        food_collision = snake_head == food_position
        
        # Check if snake head goes out of bounds
        boundary_collision = (
            snake_head[0] < 0 or 
            snake_head[0] >= self._grid_size[0] or
            snake_head[1] < 0 or 
            snake_head[1] >= self._grid_size[1]
        )
        
        return {
            "head_collision": head_collision,
            "food_collision": food_collision,
            "boundary_collision": boundary_collision
        }
    
    def check_boundaries(self, position: Tuple[int, int]) -> bool:
        """
        Check if a given position is within the game boundaries.
        
        Args:
            position: Position to check (x, y)
            
        Returns:
            True if position is within grid boundaries, False otherwise
        """
        return (
            0 <= position[0] < self._grid_size[0] and
            0 <= position[1] < self._grid_size[1]
        )
    
    def check_self_collision(self, snake_head: Tuple[int, int], 
                           snake_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake's head collides with its own body.
        
        Args:
            snake_head: Position of the snake's head (x, y)
            snake_segments: List of all snake segments (x, y)
            
        Returns:
            True if head collides with body, False otherwise
        """
        return snake_head in snake_segments[1:]
    
    def check_food_collision(self, snake_head: Tuple[int, int], 
                           food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head collides with the food.
        
        Args:
            snake_head: Position of the snake's head (x, y)
            food_position: Position of the food (x, y)
            
        Returns:
            True if head collides with food, False otherwise
        """
        return snake_head == food_position