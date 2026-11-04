"""
Snake entity implementation for the Python Snake Game.

This module contains the Snake class which handles snake movement,
growth, and position management.
"""

from typing import List, Tuple


class Snake:
    """
    Represents the snake in the Snake game.
    
    The snake is composed of a list of body segments, where each segment
    is represented by its (x, y) coordinates on the game grid.
    """

    def __init__(self, initial_position: Tuple[int, int] = (10, 10)):
        """
        Initialize the Snake with an initial position.
        
        Args:
            initial_position: The starting position of the snake's head
        """
        self._body: List[Tuple[int, int]] = [initial_position]
        self._direction: Tuple[int, int] = (1, 0)  # Start moving right
        
    @property
    def body(self) -> List[Tuple[int, int]]:
        """
        Get the current body segments of the snake.
        
        Returns:
            List of (x, y) tuples representing the snake's body segments
        """
        return self._body.copy()
    
    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the current head position of the snake.
        
        Returns:
            (x, y) tuple representing the snake's head position
        """
        return self._body[0]
    
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The snake's head moves according to the current direction,
        and the tail segment is removed to maintain the snake's length.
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
        
        The snake will grow when it eats food, extending its body
        by one segment at the tail position.
        """
        if not self._body:
            return
            
        # Get the position of the tail
        tail = self._body[-1]
        
        # Add new segment at the tail position
        self._body.append(tail)
    
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Args:
            new_direction: New direction as (dx, dy) tuple
        """
        # Prevent 180-degree turns
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._direction = new_direction
    
    def check_collision(self, position: Tuple[int, int]) -> bool:
        """
        Check if a given position collides with any part of the snake's body.
        
        Args:
            position: Position to check for collision
            
        Returns:
            True if the position collides with the snake, False otherwise
        """
        return position in self._body
    
    def get_length(self) -> int:
        """
        Get the current length of the snake.
        
        Returns:
            Number of segments in the snake's body
        """
        return len(self._body)