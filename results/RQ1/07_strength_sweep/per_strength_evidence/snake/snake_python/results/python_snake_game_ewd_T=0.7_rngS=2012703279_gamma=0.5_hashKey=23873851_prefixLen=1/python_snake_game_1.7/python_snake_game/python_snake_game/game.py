"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
interaction between the snake, food, and collision detection.
"""

import pygame
from typing import Tuple, Dict, Any
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Orchestrates the main game loop and manages game state."""
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15, 
                 initial_snake_position: list = None):
        """
        Initialize the game with specified parameters.
        
        Args:
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
            initial_snake_position: Initial position for the snake.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._snake = Snake(initial_snake_position)
        self._food = Food(grid_width, grid_height)
        self._running = False
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            str: Status message indicating the result of the game execution.
        """
        # Initialize pygame
        pygame.init()
        
        # Set up display
        cell_size = 30
        screen_width = self._grid_width * cell_size
        screen_height = self._grid_height * cell_size
        screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Clock for controlling frame rate
        clock = pygame.time.Clock()
        
        # Font for displaying messages
        font = pygame.font.Font(None, 36)
        
        # Game loop
        self._running = True
        while self._running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self._running = False
                elif event.type == pygame.KEYDOWN:
                    # Handle keyboard input for snake direction
                    if event.key == pygame.K_UP:
                        self._snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self._snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self._snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self._snake.change_direction((1, 0))
            
            # Update game state
            self._update_game_state()
            
            # Render everything
            self._render(screen, font, cell_size)
            
            # Control frame rate
            clock.tick(10)  # 10 frames per second
            
        # Clean up
        pygame.quit()
        return "success"
    
    def _update_game_state(self) -> None:
        """
        Update the game state including snake movement and collision detection.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        collisions = Collision.check_collision(
            self._snake, 
            self._food, 
            self._grid_width, 
            self._grid_height
        )
        
        # Handle food collision
        if collisions["food_collision"]:
            self._snake.grow()
            self._food.generate_food()
        
        # Check if game is over
        if collisions["head_collision"] or collisions["wall_collision"]:
            self._running = False
    
    def _render(self, screen: pygame.Surface, font: pygame.font.Font, 
                cell_size: int) -> None:
        """
        Render the game state to the screen.
        
        Args:
            screen: Pygame surface to render on.
            font: Pygame font for text rendering.
            cell_size: Size of each grid cell in pixels.
        """
        # Fill background
        screen.fill((0, 0, 0))  # Black background
        
        # Draw snake
        for segment in self._snake.segments:
            pygame.draw.rect(
                screen, 
                (0, 255, 0),  # Green color
                (segment[0] * cell_size, segment[1] * cell_size, cell_size, cell_size)
            )
        
        # Draw food
        pygame.draw.rect(
            screen, 
            (255, 0, 0),  # Red color
            (self._food.position[0] * cell_size, self._food.position[1] * cell_size, 
             cell_size, cell_size)
        )
        
        # Update display
        pygame.display.flip()
    
    def get_game_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            Dictionary containing current game state information.
        """
        return {
            "snake": self._snake.segments,
            "food": self._food.position,
            "grid_width": self._grid_width,
            "grid_height": self._grid_height
        }
    
    def reset_game(self, initial_snake_position: list = None) -> None:
        """
        Reset the game to its initial state.
        
        Args:
            initial_snake_position: New initial position for the snake.
        """
        self._snake.reset(initial_snake_position)
        self._food.reset(self._grid_width, self._grid_height)
        self._running = False