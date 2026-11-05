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
            
        # Get the current head position
        head_x, head_y = self._body[0]
        
        # Calculate new head position based on direction
        new_head_x = head_x + self._direction[0]
        new_head_y = head_y + self._direction[1]
        
        # Insert new head at the beginning of the body
        self._body.insert(0, (new_head_x, new_head_y))
        
        # Remove the tail (last element) to maintain snake length
        self._body.pop()
        
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        This method should be called when the snake eats food.
        """
        if not self._body:
            return
            
        # Get the position of the last segment (tail)
        tail_x, tail_y = self._body[-1]
        
        # Add a new segment at the tail position
        self._body.append((tail_x, tail_y))
        
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the snake's movement direction.
        
        Args:
            new_direction: A tuple representing the new direction (dx, dy).
        """
        # Prevent 180-degree turns
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._direction = new_direction
            
    def get_body(self) -> List[Tuple[int, int]]:
        """
        Get the current positions of all body segments.
        
        Returns:
            A list of tuples representing the coordinates of each body segment.
        """
        return self._body[:]
        
    def get_head(self) -> Tuple[int, int]:
        """
        Get the current position of the snake's head.
        
        Returns:
            A tuple representing the coordinates of the head.
        """
        if not self._body:
            return (0, 0)
        return self._body[0]
        
    def check_self_collision(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the snake's head has collided with any body segment,
            False otherwise.
        """
        if len(self._body) < 2:
            return False
            
        head = self.get_head()
        # Check if head collides with any body segment except the head itself
        for segment in self._body[1:]:
            if segment == head:
                return True
        return False