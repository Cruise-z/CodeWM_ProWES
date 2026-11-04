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

    def __init__(self, initial_position: Tuple[int, int] = (10, 10)) -> None:
        """
        Initialize the Snake with an initial position.
        
        Args:
            initial_position: The starting (x, y) coordinates of the snake's head.
        """
        self._body: List[Tuple[int, int]] = [initial_position]
        self._direction: Tuple[int, int] = (1, 0)  # Start moving right
        
    @property
    def body(self) -> List[Tuple[int, int]]:
        """
        Get the current body segments of the snake.
        
        Returns:
            List of (x, y) coordinates representing each segment of the snake.
        """
        return self._body.copy()
    
    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the current head position of the snake.
        
        Returns:
            (x, y) coordinates of the snake's head.
        """
        return self._body[0]
    
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The head moves according to the current direction, and the tail
        segment is removed to maintain the snake's length until it grows.
        """
        if not self._body:
            return
            
        # Calculate new head position based on current direction
        head_x, head_y = self._body[0]
        dx, dy = self._direction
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
        tail = self._body[-1]
        
        # Add new segment at the tail position
        self._body.append(tail)
    
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Args:
            new_direction: New direction as (dx, dy) tuple.
        """
        # Prevent 180-degree turns (can't reverse into own body)
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._direction = new_direction
    
    def reset(self, initial_position: Tuple[int, int] = (10, 10)) -> None:
        """
        Reset the snake to its initial state.
        
        Args:
            initial_position: The starting (x, y) coordinates of the snake's head.
        """
        self._body = [initial_position]
        self._direction = (1, 0)