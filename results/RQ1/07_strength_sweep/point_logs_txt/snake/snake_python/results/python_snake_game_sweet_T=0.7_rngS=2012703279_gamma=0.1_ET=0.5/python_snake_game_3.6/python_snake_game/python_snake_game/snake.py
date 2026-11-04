"""
Snake entity implementation for the Python Snake Game.

This module contains the Snake class which handles snake movement,
growth, and position tracking.
"""

from typing import List, Tuple
from collections import deque


class Snake:
    """Represents the snake in the game with its position and movement logic."""
    
    def __init__(self, initial_position: List[Tuple[int, int]] = None):
        """
        Initialize the snake with an optional initial position.
        
        Args:
            initial_position: List of (x, y) tuples representing the snake's body segments.
                              Defaults to a horizontal line of 3 segments at center.
        """
        if initial_position is None:
            # Default initial position: 3 segments horizontally centered
            self.body = deque([
                (10, 10),
                (9, 10),
                (8, 10)
            ])
        else:
            self.body = deque(initial_position)
            
        # Direction the snake is currently moving: (dx, dy)
        self.direction = (1, 0)  # Start moving right
        
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The head moves forward while the tail follows. The method modifies
        the snake's body in-place.
        """
        # Get current head position
        head_x, head_y = self.body[0]
        
        # Calculate new head position based on direction
        new_head = (head_x + self.direction[0], head_y + self.direction[1])
        
        # Add new head position
        self.body.appendleft(new_head)
        
        # Remove tail (unless we're growing)
        self.body.pop()
        
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        This is called when the snake eats food. The tail segment is
        preserved but a new head segment is added.
        """
        # Add new segment at the tail position
        tail = self.body[-1]
        self.body.append(tail)
        
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the snake's movement direction.
        
        Args:
            new_direction: Tuple (dx, dy) representing the new direction.
                          Must be perpendicular to current direction to prevent 
                          180-degree turns.
        """
        # Prevent 180-degree turns
        if (new_direction[0] * -1, new_direction[1] * -1) != self.direction:
            self.direction = new_direction
            
    def get_head_position(self) -> Tuple[int, int]:
        """
        Get the current position of the snake's head.
        
        Returns:
            Tuple (x, y) representing the head position.
        """
        return self.body[0]
        
    def get_body_positions(self) -> List[Tuple[int, int]]:
        """
        Get all positions of the snake's body segments.
        
        Returns:
            List of tuples (x, y) representing each body segment position.
        """
        return list(self.body)
        
    def check_collision_with_self(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the snake's head has collided with any part of its body,
            False otherwise.
        """
        head = self.get_head_position()
        # Check if head position matches any body segment (excluding head itself)
        for i, segment in enumerate(self.body):
            if i == 0:  # Skip head
                continue
            if segment == head:
                return True
        return False