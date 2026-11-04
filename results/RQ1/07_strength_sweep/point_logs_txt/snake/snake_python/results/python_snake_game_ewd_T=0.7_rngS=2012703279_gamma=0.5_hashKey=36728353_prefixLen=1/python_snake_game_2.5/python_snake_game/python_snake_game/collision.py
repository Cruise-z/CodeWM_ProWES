"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles all collision
detection logic for the snake game, including wall collisions,
self-collisions, and food collisions.
"""

from typing import Tuple, List
import pygame


class Collision:
    """Handles collision detection for the snake game."""
    
    def __init__(self, grid_size: Tuple[int, int] = (20, 20)) -> None:
        """
        Initialize the collision detector with grid size.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
        """
        self._grid_size = grid_size
    
    def check_wall_collision(self, head_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the wall.
        
        Args:
            head_position: The current position of the snake's head
            
        Returns:
            True if collision with wall occurred, False otherwise
        """
        x, y = head_position
        
        # Check if head position is outside grid boundaries
        if (x < 0 or x >= self._grid_size[0] or 
            y < 0 or y >= self._grid_size[1]):
            return True
            
        return False
    
    def check_self_collision(self, head_position: Tuple[int, int], 
                           snake_body: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake's head has collided with its own body.
        
        Args:
            head_position: The current position of the snake's head
            snake_body: List of tuples representing the snake's body positions
            
        Returns:
            True if collision with self occurred, False otherwise
        """
        # Skip the head position (index 0) when checking for self collision
        for i, segment in enumerate(snake_body):
            if i == 0:
                continue
            if segment == head_position:
                return True
                
        return False
    
    def check_food_collision(self, head_position: Tuple[int, int], 
                           food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            head_position: The current position of the snake's head
            food_position: The current position of the food
            
        Returns:
            True if collision with food occurred, False otherwise
        """
        return head_position == food_position
    
    def check_collision(self, head_position: Tuple[int, int], 
                       snake_body: List[Tuple[int, int]], 
                       food_position: Tuple[int, int]) -> bool:
        """
        Check all types of collisions for the snake.
        
        Args:
            head_position: The current position of the snake's head
            snake_body: List of tuples representing the snake's body positions
            food_position: The current position of the food
            
        Returns:
            True if any collision occurred, False otherwise
        """
        # Check wall collision
        if self.check_wall_collision(head_position):
            return True
            
        # Check self collision
        if self.check_self_collision(head_position, snake_body):
            return True
            
        return False
    
    def reset(self, grid_size: Tuple[int, int] = (20, 20)) -> None:
        """
        Reset the collision detector with new grid size.
        
        Args:
            grid_size: The new dimensions of the game grid (width, height)
        """
        self._grid_size = grid_size