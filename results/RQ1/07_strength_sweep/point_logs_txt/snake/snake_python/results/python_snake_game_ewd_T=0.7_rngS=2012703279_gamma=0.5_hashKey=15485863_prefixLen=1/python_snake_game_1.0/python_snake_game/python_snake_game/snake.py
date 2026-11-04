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
    
    The snake is composed of a list of body segments, each with a position.
    It can move in four directions and grow when it eats food.
    """
    
    def __init__(self, initial_position: Tuple[int, int] = (10, 10)):
        """
        Initialize the Snake with an initial position.
        
        Args:
            initial_position: The starting position of the snake's head.
        """
        self._body: List[Tuple[int, int]] = [initial_position]
        self._direction: str = "RIGHT"
        self._growth_pending: int = 0
        
    @property
    def body(self) -> List[Tuple[int, int]]:
        """
        Get the current body segments of the snake.
        
        Returns:
            List of (x, y) positions representing each segment.
        """
        return self._body.copy()
    
    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the current head position of the snake.
        
        Returns:
            Position of the snake's head as (x, y).
        """
        return self._body[0]
    
    def move(self, bounds: Tuple[int, int]) -> bool:
        """
        Move the snake one step in its current direction.
        
        Args:
            bounds: Width and height of the game area.
            
        Returns:
            True if the move was successful, False if collision occurred.
        """
        if not self._body:
            return False
            
        # Calculate new head position based on direction
        head_x, head_y = self._body[0]
        if self._direction == "UP":
            new_head = (head_x, head_y - 1)
        elif self._direction == "DOWN":
            new_head = (head_x, head_y + 1)
        elif self._direction == "LEFT":
            new_head = (head_x - 1, head_y)
        elif self._direction == "RIGHT":
            new_head = (head_x + 1, head_y)
        else:
            # Invalid direction, don't move
            return True
            
        # Check for collisions with boundaries
        width, height = bounds
        if (new_head[0] < 0 or new_head[0] >= width or 
            new_head[1] < 0 or new_head[1] >= height):
            return False
            
        # Check for collisions with self
        collision_checker = Collision()
        if collision_checker.check_collision(new_head, self._body):
            return False
            
        # Add new head
        self._body.insert(0, new_head)
        
        # Remove tail if no growth is pending
        if self._growth_pending <= 0:
            self._body.pop()
        else:
            self._growth_pending -= 1
            
        return True
    
    def change_direction(self, direction: str) -> None:
        """
        Change the direction of the snake.
        
        Args:
            direction: New direction ("UP", "DOWN", "LEFT", or "RIGHT").
        """
        # Prevent 180-degree turns
        if ((direction == "UP" and self._direction != "DOWN") or
            (direction == "DOWN" and self._direction != "UP") or
            (direction == "LEFT" and self._direction != "RIGHT") or
            (direction == "RIGHT" and self._direction != "LEFT")):
            self._direction = direction
    
    def grow(self) -> None:
        """
        Increase the snake's size by one segment.
        
        The growth occurs at the next move operation.
        """
        self._growth_pending += 1