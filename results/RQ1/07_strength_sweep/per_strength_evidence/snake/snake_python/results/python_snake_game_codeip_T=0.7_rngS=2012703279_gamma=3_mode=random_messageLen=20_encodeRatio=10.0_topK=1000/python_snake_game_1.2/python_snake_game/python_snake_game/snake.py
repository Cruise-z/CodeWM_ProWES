"""
Snake entity implementation for the Python Snake Game.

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
            initial_position: The starting position of the snake (x, y).
        """
        self._position: List[Tuple[int, int]] = [initial_position]
        self._direction: Tuple[int, int] = (1, 0)  # Start moving right
        
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The snake's head moves according to its direction, and the tail
        follows by removing the last segment.
        """
        if not self._position:
            return
            
        # Calculate new head position
        head_x, head_y = self._position[0]
        dx, dy = self._direction
        new_head = (head_x + dx, head_y + dy)
        
        # Add new head position
        self._position.insert(0, new_head)
        
        # Remove tail (last segment)
        self._position.pop()
        
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The new segment is added at the position of the current tail.
        """
        if not self._position:
            return
            
        # Get the position of the tail
        tail = self._position[-1]
        
        # Add new segment at the tail position
        self._position.append(tail)
        
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the snake's direction.
        
        Args:
            new_direction: New direction as (dx, dy) tuple.
        """
        # Prevent 180-degree turns
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._direction = new_direction
            
    def get_head_position(self) -> Tuple[int, int]:
        """
        Get the position of the snake's head.
        
        Returns:
            The (x, y) coordinates of the snake's head.
        """
        if not self._position:
            return (0, 0)
        return self._position[0]
        
    def get_body_positions(self) -> List[Tuple[int, int]]:
        """
        Get all body positions excluding the head.
        
        Returns:
            List of (x, y) coordinates for each body segment.
        """
        return self._position[1:]
        
    def get_all_positions(self) -> List[Tuple[int, int]]:
        """
        Get all positions of the snake including head and body.
        
        Returns:
            List of (x, y) coordinates for all segments.
        """
        return self._position[:]
        
    def check_collision_with_self(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the snake has collided with itself, False otherwise.
        """
        if len(self._position) < 2:
            return False
            
        head = self.get_head_position()
        body = self.get_body_positions()
        
        # Check if head collides with any body segment
        return head in body