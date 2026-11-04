"""
Snake entity implementation for the Python Snake Game.

This module defines the Snake class which handles snake movement,
growth, and position tracking.
"""

from typing import List, Tuple
from python_snake_game.collision import Collision


class Snake:
    """
    Represents the snake in the Snake Game.
    
    The snake is composed of a list of body segments and has methods
    to move, grow, and check for collisions.
    """
    
    def __init__(self, initial_position: Tuple[int, int] = (10, 10)):
        """
        Initialize the snake with an initial position.
        
        Args:
            initial_position: The starting position of the snake's head.
        """
        self._body: List[Tuple[int, int]] = [initial_position]
        self._direction: Tuple[int, int] = (1, 0)  # Start moving right
        
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The head moves according to the current direction, and the tail
        is removed to maintain the snake's length until it grows.
        """
        if not self._body:
            return
            
        # Get current head position
        head_x, head_y = self._body[0]
        dx, dy = self._direction
        
        # Calculate new head position
        new_head = (head_x + dx, head_y + dy)
        
        # Add new head position to the beginning of the body
        self._body.insert(0, new_head)
        
        # Remove the last segment (tail) to maintain snake length
        self._body.pop()
        
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        This method should be called when the snake eats food.
        """
        if not self._body:
            return
            
        # Get the position of the tail
        tail_x, tail_y = self._body[-1]
        
        # Add new segment at the tail position
        self._body.append((tail_x, tail_y))
        
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Args:
            new_direction: A tuple representing the new direction (dx, dy).
        """
        # Prevent 180-degree turns
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._direction = new_direction
            
    def get_body(self) -> List[Tuple[int, int]]:
        """
        Get the current body positions of the snake.
        
        Returns:
            A list of tuples representing the positions of each segment.
        """
        return self._body.copy()
        
    def get_head(self) -> Tuple[int, int]:
        """
        Get the position of the snake's head.
        
        Returns:
            A tuple representing the head position.
        """
        if not self._body:
            return (0, 0)
        return self._body[0]
        
    def check_collision(self, food_position: Tuple[int, int], 
                       grid_size: Tuple[int, int]) -> bool:
        """
        Check if the snake has collided with itself or the boundaries.
        
        Args:
            food_position: Position of the food item.
            grid_size: Size of the game grid (width, height).
            
        Returns:
            True if collision occurred, False otherwise.
        """
        # Check boundary collision
        head_x, head_y = self.get_head()
        grid_width, grid_height = grid_size
        
        if (head_x < 0 or head_x >= grid_width or 
            head_y < 0 or head_y >= grid_height):
            return True
            
        # Check self collision (excluding head)
        body_without_head = self._body[1:]
        if self.get_head() in body_without_head:
            return True
            
        return False