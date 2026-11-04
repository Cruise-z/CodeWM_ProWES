"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that manages the game lifecycle and interactions.
    
    This class handles the game loop, user input, and coordination between
    the snake, food, and collision systems.
    """
    
    def __init__(self, grid_size: Tuple[int, int] = (20, 20), 
                 initial_snake_position: Tuple[int, int] = (100, 100),
                 cell_size: int = 20):
        """
        Initialize the game with default settings.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
            initial_snake_position: The starting position of the snake
            cell_size: The size of each grid cell in pixels
        """
        self._grid_size = grid_size
        self._cell_size = cell_size
        
        # Initialize game objects
        self._snake = Snake(initial_snake_position)
        self._food = Food(grid_size)
        self._collision = Collision(grid_size)
        
        # Game state
        self._score = 0
        self._game_over = False
        
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method handles the game cycle including input processing,
        updating game state, and rendering the display.
        """
        # Initialize pygame
        pygame.init()
        
        # Set up display
        screen_width = self._grid_size[0] * self._cell_size
        screen_height = self._grid_size[1] * self._cell_size
        screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Set up clock for consistent frame rate
        clock = pygame.time.Clock()
        
        # Main game loop
        running = True
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    self._handle_input(event.key)
            
            # Update game state
            self._update()
            
            # Render everything
            self._render(screen)
            
            # Control game speed
            clock.tick(10)  # 10 FPS
        
        # Clean up
        pygame.quit()
    
    def _handle_input(self, key: int) -> None:
        """
        Handle keyboard input to control the snake.
        
        Args:
            key: The pressed key code
        """
        # Map keys to directions
        key_directions = {
            pygame.K_UP: (0, -1),
            pygame.K_DOWN: (0, 1),
            pygame.K_LEFT: (-1, 0),
            pygame.K_RIGHT: (1, 0)
        }
        
        if key in key_directions:
            self._snake.change_direction(key_directions[key])
    
    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        This includes moving the snake, checking collisions, and handling
        food consumption.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check if snake ate food
        if self._collision.check_collision(self._snake, self._food):
            self._snake.grow()
            self._food.generate_food()
            self._score += 1
        
        # Check for game over conditions
        if self._collision.check_game_over(self._snake, self._food):
            self._game_over = True
    
    def _render(self, screen: pygame.Surface) -> None:
        """
        Render the current game state to the screen.
        
        Args:
            screen: The pygame surface to draw on
        """
        # Fill screen with black background
        screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.get_segments():
            rect = pygame.Rect(
                segment[0] * self._cell_size,
                segment[1] * self._cell_size,
                self._cell_size,
                self._cell_size
            )
            pygame.draw.rect(screen, (0, 255, 0), rect)
        
        # Draw food
        food_pos = self._food.get_position()
        food_rect = pygame.Rect(
            food_pos[0] * self._cell_size,
            food_pos[1] * self._cell_size,
            self._cell_size,
            self._cell_size
        )
        pygame.draw.rect(screen, (255, 0, 0), food_rect)
        
        # Update display
        pygame.display.flip()