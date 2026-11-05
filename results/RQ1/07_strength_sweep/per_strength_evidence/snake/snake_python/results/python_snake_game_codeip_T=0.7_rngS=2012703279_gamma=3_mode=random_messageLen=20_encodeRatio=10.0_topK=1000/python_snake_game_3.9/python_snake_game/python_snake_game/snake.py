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
            
        head_x, head_y = self._body[0]
        dx, dy = self._direction
        new_head = (head_x + dx, head_y + dy)
        
        # Add new head position
        self._body.insert(0, new_head)
        
        # Remove tail (unless growing)
        self._body.pop()
        
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The snake grows when it eats food. This method adds a new segment
        to the end of the snake's body.
        """
        if not self._body:
            return
            
        # Add a new segment at the tail position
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
            
    def get_head_position(self) -> Tuple[int, int]:
        """
        Get the current position of the snake's head.
        
        Returns:
            The (x, y) coordinates of the snake head.
        """
        if not self._body:
            return (0, 0)
        return self._body[0]
        
    def get_body_positions(self) -> List[Tuple[int, int]]:
        """
        Get all positions occupied by the snake's body.
        
        Returns:
            List of (x, y) coordinates for each body segment.
        """
        return self._body.copy()
        
    def check_collision_with_self(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the snake has collided with itself, False otherwise.
        """
        if len(self._body) < 2:
            return False
            
        head = self._body[0]
        # Check if head collides with any body segment
        for segment in self._body[1:]:
            if segment == head:
                return True
        return False
        
    def check_collision_with_boundary(self, width: int, height: int) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            width: Width of the game area.
            height: Height of the game area.
            
        Returns:
            True if the snake has collided with the boundary, False otherwise.
        """
        head_x, head_y = self.get_head_position()
        return (head_x < 0 or head_x >= width or 
                head_y < 0 or head_y >= height)
        
    def reset(self, initial_position: Tuple[int, int] = (10, 10)) -> None:
        """
        Reset the snake to its initial state.
        
        Args:
            initial_position: The starting position of the snake head (x, y).
        """
        self._body = [initial_position]
        self._direction = (1, 0)