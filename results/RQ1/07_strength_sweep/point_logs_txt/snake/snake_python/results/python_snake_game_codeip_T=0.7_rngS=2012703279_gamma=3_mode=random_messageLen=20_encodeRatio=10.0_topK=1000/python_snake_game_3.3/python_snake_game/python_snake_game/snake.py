"""
Snake entity module for the Python Snake Game.

This module contains the Snake class which handles snake movement,
growth, and position tracking.
"""

from typing import List, Tuple
from python_snake_game.collision import Collision


class Snake:
    """Represents the snake in the game."""
    
    def __init__(self, initial_position: Tuple[int, int] = (10, 10)):
        """
        Initialize the snake with an initial position.
        
        Args:
            initial_position: The starting position of the snake head (x, y).
        """
        self._body: List[Tuple[int, int]] = [initial_position]
        self._direction: Tuple[int, int] = (1, 0)  # Start moving right
        
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The head moves according to the current direction, and the tail
        follows by removing the last segment.
        """
        if not self._body:
            return
            
        # Calculate new head position
        head_x, head_y = self._body[0]
        dx, dy = self._direction
        new_head = (head_x + dx, head_y + dy)
        
        # Add new head and remove tail
        self._body = [new_head] + self._body[:-1]
        
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The new segment is added at the same position as the current tail
        to simulate growth when food is consumed.
        """
        if not self._body:
            return
            
        # Add new segment at the tail position
        tail = self._body[-1]
        self._body.append(tail)
        
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the snake's movement direction.
        
        Args:
            new_direction: New direction as (dx, dy) tuple.
        """
        # Prevent 180-degree turns
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._direction = new_direction
            
    def get_body(self) -> List[Tuple[int, int]]:
        """
        Get the current body positions of the snake.
        
        Returns:
            List of tuples representing the snake's body segments.
        """
        return self._body.copy()
        
    def get_head(self) -> Tuple[int, int]:
        """
        Get the current head position of the snake.
        
        Returns:
            Tuple representing the snake's head position (x, y).
        """
        if not self._body:
            return (0, 0)
        return self._body[0]
        
    def check_collision_with_self(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if collision detected, False otherwise.
        """
        if len(self._body) < 2:
            return False
            
        head = self.get_head()
        # Check if head collides with any body segment
        for segment in self._body[1:]:
            if segment == head:
                return True
        return False
        
    def check_collision_with_boundaries(
        self, 
        grid_width: int, 
        grid_height: int
    ) -> bool:
        """
        Check if the snake has collided with game boundaries.
        
        Args:
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
            
        Returns:
            True if collision detected, False otherwise.
        """
        head = self.get_head()
        head_x, head_y = head
        
        # Check boundaries
        if head_x < 0 or head_x >= grid_width:
            return True
        if head_y < 0 or head_y >= grid_height:
            return True
            
        return False