"""
Snake entity implementation for the Python Snake Game.

This module contains the Snake class which handles snake movement,
growth, and position tracking.
"""

from typing import List, Tuple
from python_snake_game.collision import Collision


class Snake:
    """
    Represents the snake in the game.
    
    The snake is composed of a list of body segments, each with x,y coordinates.
    It can move in four directions and grow when it eats food.
    """
    
    def __init__(self, initial_position: Tuple[int, int] = (10, 10)):
        """
        Initialize the snake with an initial position.
        
        Args:
            initial_position: Tuple of (x, y) coordinates for the snake's head
        """
        self._body: List[Tuple[int, int]] = [initial_position]
        self._direction: str = "RIGHT"
        self._growth_pending: int = 0
        
    @property
    def body(self) -> List[Tuple[int, int]]:
        """
        Get the current body segments of the snake.
        
        Returns:
            List of (x, y) tuples representing each segment position
        """
        return self._body.copy()
    
    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the current head position of the snake.
        
        Returns:
            Tuple of (x, y) coordinates for the head position
        """
        return self._body[0]
    
    @property
    def direction(self) -> str:
        """
        Get the current movement direction of the snake.
        
        Returns:
            String representing the direction ('UP', 'DOWN', 'LEFT', 'RIGHT')
        """
        return self._direction
    
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the snake's body by removing the tail and adding a new head
        at the appropriate position based on the current direction.
        """
        if not self._body:
            return
            
        # Get current head position
        head_x, head_y = self._body[0]
        
        # Calculate new head position based on direction
        if self._direction == "UP":
            new_head = (head_x, head_y - 1)
        elif self._direction == "DOWN":
            new_head = (head_x, head_y + 1)
        elif self._direction == "LEFT":
            new_head = (head_x - 1, head_y)
        elif self._direction == "RIGHT":
            new_head = (head_x + 1, head_y)
        else:
            # Invalid direction - keep current head position
            new_head = (head_x, head_y)
            
        # Add new head position
        self._body.insert(0, new_head)
        
        # Remove tail if no growth is pending
        if self._growth_pending <= 0:
            self._body.pop()
        else:
            # Decrease growth counter
            self._growth_pending -= 1
    
    def grow(self) -> None:
        """
        Grow the snake by one segment.
        
        The snake will grow by one segment in the next move operation.
        """
        self._growth_pending += 1
    
    def change_direction(self, new_direction: str) -> None:
        """
        Change the snake's movement direction.
        
        Args:
            new_direction: String representing the new direction
                          ('UP', 'DOWN', 'LEFT', 'RIGHT')
        """
        # Prevent 180-degree turns
        if (
            (new_direction == "UP" and self._direction != "DOWN") or
            (new_direction == "DOWN" and self._direction != "UP") or
            (new_direction == "LEFT" and self._direction != "RIGHT") or
            (new_direction == "RIGHT" and self._direction != "LEFT")
        ):
            self._direction = new_direction
    
    def check_collision(self, bounds: Tuple[int, int]) -> bool:
        """
        Check if the snake has collided with itself or boundaries.
        
        Args:
            bounds: Tuple of (width, height) representing game area dimensions
            
        Returns:
            True if collision occurred, False otherwise
        """
        # Check boundary collision
        head_x, head_y = self.head
        width, height = bounds
        
        if head_x < 0 or head_x >= width or head_y < 0 or head_y >= height:
            return True
            
        # Check self collision (skip head comparison)
        for segment in self._body[1:]:
            if segment == self.head:
                return True
                
        return False
    
    def reset(self, initial_position: Tuple[int, int] = (10, 10)) -> None:
        """
        Reset the snake to its initial state.
        
        Args:
            initial_position: Tuple of (x, y) coordinates for the snake's head
        """
        self._body = [initial_position]
        self._direction = "RIGHT"
        self._growth_pending = 0