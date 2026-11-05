"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Main game class that orchestrates the game lifecycle."""
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15):
        """
        Initialize the game with specified grid dimensions.
        
        Args:
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._snake = Snake()
        self._food = Food(grid_width, grid_height)
        self._collision = Collision(grid_width, grid_height)
        self._game_over = False
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            str: Status message indicating the result of the game execution.
        """
        # In a real implementation, this would contain the main game loop
        # For now, we'll simulate a basic game flow
        self._initialize_game()
        
        # Simulate a few game steps
        self._simulate_game_step()
        self._simulate_game_step()
        
        # Check game state
        if self._game_over:
            return "game_over"
        else:
            return "success"
    
    def _initialize_game(self) -> None:
        """Initialize the game state."""
        # Reset snake and food positions
        self._snake.reset()
        self._food.reset()
        self._game_over = False
    
    def _simulate_game_step(self) -> None:
        """Simulate a single game step."""
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        collision_result = self._collision.check_collision(self._snake, self._food)
        
        # Handle collisions
        if collision_result["head_collision"] or collision_result["boundary_collision"]:
            self._game_over = True
        elif collision_result["food_collision"]:
            # Snake ate food - grow snake and generate new food
            self._snake.grow()
            self._food.generate_food()
    
    @property
    def snake(self) -> Snake:
        """
        Get the snake instance.
        
        Returns:
            Snake: The snake instance.
        """
        return self._snake
    
    @property
    def food(self) -> Food:
        """
        Get the food instance.
        
        Returns:
            Food: The food instance.
        """
        return self._food
    
    @property
    def collision(self) -> Collision:
        """
        Get the collision detector instance.
        
        Returns:
            Collision: The collision detector instance.
        """
        return self._collision