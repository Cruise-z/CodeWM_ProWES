"""
Game orchestration module for the Python Snake Game.

This module manages the overall game lifecycle, including initializing game components,
handling the main game loop, processing user input, updating game state, and rendering
the game display.
"""

import pygame
from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Orchestrates the overall game flow and manages game components.
    
    This class handles the main game loop, user input processing, game state updates,
    and rendering of the game elements.
    """
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15, cell_size: int = 30):
        """
        Initialize the game with specified grid dimensions and cell size.
        
        Args:
            grid_width: Number of cells horizontally in the game grid (default: 20)
            grid_height: Number of cells vertically in the game grid (default: 15)
            cell_size: Size of each grid cell in pixels (default: 30)
        """
        # Game configuration
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._cell_size = cell_size
        
        # Game components
        self._snake = Snake(
            initial_position=(grid_width // 2, grid_height // 2),
            initial_length=3
        )
        self._food = Food(grid_width, grid_height)
        self._collision = Collision(grid_width, grid_height)
        
        # Game state
        self._running = False
        self._game_over = False
        self._score = 0
        
        # Pygame setup
        self._screen = None
        self._clock = None
    
    def _initialize_pygame(self) -> None:
        """Initialize Pygame display and clock."""
        pygame.init()
        screen_width = self._grid_width * self._cell_size
        screen_height = self._grid_height * self._cell_size
        self._screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        self._clock = pygame.time.Clock()
    
    def _handle_input(self) -> None:
        """Process user input for snake direction changes."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._running = False
            elif event.type == pygame.KEYDOWN:
                if not self._game_over:
                    # Handle arrow key inputs for snake direction
                    if event.key == pygame.K_UP:
                        self._snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self._snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self._snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self._snake.change_direction((1, 0))
                else:
                    # Restart game on spacebar after game over
                    if event.key == pygame.K_SPACE:
                        self._restart_game()
    
    def _update_game_state(self) -> None:
        """Update the game state including snake movement and collision checking."""
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        wall_collision = self._collision.check_wall_collision(self._snake)
        self._game_over = wall_collision or self._collision.check_self_collision(self._snake)
        
        # Check for food collision
        if self._collision.check_food_collision(self._snake, self._food):
            # Grow snake and generate new food
            self._snake.grow()
            self._food.generate_food()
            self._score += 10
    
    def _render(self) -> None:
        """Render the current game state to the screen."""
        # Fill the screen with black background
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.get_segments():
            segment_rect = pygame.Rect(
                segment[0] * self._cell_size,
                segment[1] * self._cell_size,
                self._cell_size,
                self._cell_size
            )
            pygame.draw.rect(self._screen, (0, 255, 0), segment_rect)
        
        # Draw food
        food_pos = self._food.get_position()
        food_rect = pygame.Rect(
            food_pos[0] * self._cell_size,
            food_pos[1] * self._cell_size,
            self._cell_size,
            self._cell_size
        )
        pygame.draw.rect(self._screen, (255, 0, 0), food_rect)
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self._game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            restart_font = pygame.font.Font(None, 36)
            restart_text = restart_font.render("Press SPACE to restart", True, (255, 255, 255))
            
            # Center the game over text
            game_over_rect = game_over_text.get_rect(center=(self._screen.get_width()//2, self._screen.get_height()//2 - 30))
            restart_rect = restart_text.get_rect(center=(self._screen.get_width()//2, self._screen.get_height()//2 + 30))
            
            self._screen.blit(game_over_text, game_over_rect)
            self._screen.blit(restart_text, restart_rect)
        
        # Update the display
        pygame.display.flip()
    
    def _restart_game(self) -> None:
        """Restart the game with initial state."""
        self._snake = Snake(
            initial_position=(self._grid_width // 2, self._grid_height // 2),
            initial_length=3
        )
        self._food = Food(self._grid_width, self._grid_height)
        self._game_over = False
        self._score = 0
    
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game environment, processes events,
        updates game state, and renders the display until the game is closed.
        """
        self._initialize_pygame()
        self._running = True
        
        while self._running:
            self._handle_input()
            self._update_game_state()
            self._render()
            self._clock.tick(10)  # Control game speed (10 FPS)
        
        pygame.quit()