"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Optional, Tuple
from .snake import Snake, Direction
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the snake game logic.
    
    This class manages the game state, including the snake, food, and
    collision detection, and controls the game loop.
    """
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15, cell_size: int = 30):
        """
        Initialize the game with default parameters.
        
        Args:
            grid_width: Width of the game grid in cells.
            grid_height: Height of the game grid in cells.
            cell_size: Size of each cell in pixels.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._cell_size = cell_size
        
        # Initialize game objects
        initial_snake_body = [(10, 10), (9, 10), (8, 10)]
        self._snake = Snake(initial_snake_body)
        self._food = Food(grid_width, grid_height)
        self._collision = Collision(grid_width, grid_height)
        
        # Game state
        self._game_over = False
        self._score = 0
        
        # Initialize pygame
        pygame.init()
        self._screen = pygame.display.set_mode(
            (grid_width * cell_size, grid_height * cell_size)
        )
        pygame.display.set_caption("Python Snake Game")
        self._clock = pygame.time.Clock()
    
    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Returns:
            Optional[str]: Game result status or None if successful.
        """
        running = True
        
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    self._handle_keydown(event.key)
            
            # Update game state
            self._update()
            
            # Render the game
            self._render()
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
        
        # Clean up pygame
        pygame.quit()
        
        if self._game_over:
            return f"Game Over! Final Score: {self._score}"
        return None
    
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for controlling the snake.
        
        Args:
            key: The pressed key code.
        """
        if key == pygame.K_UP:
            self._snake.change_direction(Direction.UP)
        elif key == pygame.K_DOWN:
            self._snake.change_direction(Direction.DOWN)
        elif key == pygame.K_LEFT:
            self._snake.change_direction(Direction.LEFT)
        elif key == pygame.K_RIGHT:
            self._snake.change_direction(Direction.RIGHT)
    
    def _update(self) -> None:
        """
        Update the game state for one frame.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if (self._collision.check_boundary_collision(self._snake) or
            self._collision.check_self_collision(self._snake)):
            self._game_over = True
            return
        
        # Check if snake ate food
        if self._collision.check_collision(self._snake, self._food):
            self._snake.grow()
            self._food.generate_food()
            self._score += 10
    
    def _render(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Fill the screen with black
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.body:
            rect = pygame.Rect(
                segment[0] * self._cell_size,
                segment[1] * self._cell_size,
                self._cell_size,
                self._cell_size
            )
            pygame.draw.rect(self._screen, (0, 255, 0), rect)
        
        # Draw food
        food_rect = pygame.Rect(
            self._food.position[0] * self._cell_size,
            self._food.position[1] * self._cell_size,
            self._cell_size,
            self._cell_size
        )
        pygame.draw.rect(self._screen, (255, 0, 0), food_rect)
        
        # Update display
        pygame.display.flip()