"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, Dict, Any
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Main game class that orchestrates the game flow."""
    
    def __init__(self, 
                 grid_width: int = 20, 
                 grid_height: int = 15,
                 initial_snake_position: Tuple[int, int] = (10, 7),
                 initial_direction: Tuple[int, int] = (1, 0)) -> None:
        """
        Initialize the game with default settings.
        
        Args:
            grid_width: Width of the game grid in cells
            grid_height: Height of the game grid in cells
            initial_snake_position: Starting position of the snake
            initial_direction: Initial movement direction of the snake
        """
        # Game constants
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._cell_size = 30
        self._screen_width = grid_width * self._cell_size
        self._screen_height = grid_height * self._cell_size
        
        # Initialize game objects
        self._snake = Snake(initial_snake_position, initial_direction)
        self._food = Food(grid_width, grid_height)
        self._collision = Collision(grid_width, grid_height)
        
        # Game state
        self._score = 0
        self._game_over = False
        self._running = False
        
    def _initialize_screen(self) -> None:
        """Initialize the pygame screen."""
        pygame.display.set_caption("Python Snake Game")
        pygame.display.set_mode((self._screen_width, self._screen_height))
        
    def _handle_events(self) -> None:
        """Handle pygame events including keyboard input."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._running = False
            elif event.type == pygame.KEYDOWN:
                if not self._game_over:
                    # Handle arrow key inputs for direction changes
                    if event.key == pygame.K_UP:
                        self._snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self._snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self._snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self._snake.change_direction((1, 0))
                else:
                    # Restart game on spacebar when game over
                    if event.key == pygame.K_SPACE:
                        self._restart_game()
    
    def _update(self) -> None:
        """Update game state including snake movement and collision checks."""
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check collisions
        snake_head = self._snake.head
        snake_body = self._snake.body
        food_position = self._food.position
        
        collision_results = self._collision.check_collision(
            snake_head, food_position, snake_body
        )
        
        # Handle different types of collisions
        if collision_results["head_wall_collision"]:
            self._game_over = True
        elif collision_results["head_self_collision"]:
            self._game_over = True
        elif collision_results["food_collision"]:
            # Snake eats food
            self._snake.grow()
            self._score += 10
            # Generate new food
            self._food.generate_food(snake_body)
    
    def _draw(self) -> None:
        """Draw all game elements to the screen."""
        # Fill the screen with black background
        pygame.display.get_surface().fill((0, 0, 0))
        
        # Draw snake
        snake_color = (0, 255, 0)  # Green
        for segment in self._snake.body:
            rect = pygame.Rect(
                segment[0] * self._cell_size,
                segment[1] * self._cell_size,
                self._cell_size,
                self._cell_size
            )
            pygame.draw.rect(pygame.display.get_surface(), snake_color, rect)
        
        # Draw food
        food_color = (255, 0, 0)  # Red
        food_rect = pygame.Rect(
            self._food.position[0] * self._cell_size,
            self._food.position[1] * self._cell_size,
            self._cell_size,
            self._cell_size
        )
        pygame.draw.rect(pygame.display.get_surface(), food_color, food_rect)
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        pygame.display.get_surface().blit(score_text, (10, 10))
        
        # Draw game over message
        if self._game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            restart_font = pygame.font.Font(None, 36)
            restart_text = restart_font.render("Press SPACE to restart", True, (255, 255, 255))
            
            # Center the text on screen
            game_over_rect = game_over_text.get_rect(center=(self._screen_width // 2, self._screen_height // 2 - 20))
            restart_rect = restart_text.get_rect(center=(self._screen_width // 2, self._screen_height // 2 + 20))
            
            pygame.display.get_surface().blit(game_over_text, game_over_rect)
            pygame.display.get_surface().blit(restart_text, restart_rect)
        
        # Update display
        pygame.display.flip()
    
    def _restart_game(self) -> None:
        """Restart the game with initial state."""
        self._snake = Snake((10, 7), (1, 0))
        self._food.generate_food(self._snake.body)
        self._score = 0
        self._game_over = False
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            Status message indicating the outcome of the game run
        """
        # Initialize pygame
        pygame.init()
        self._initialize_screen()
        
        # Clock for controlling game speed
        clock = pygame.time.Clock()
        
        # Generate initial food
        self._food.generate_food(self._snake.body)
        
        # Main game loop
        self._running = True
        while self._running:
            # Handle events
            self._handle_events()
            
            # Update game state
            self._update()
            
            # Draw everything
            self._draw()
            
            # Control game speed (FPS)
            clock.tick(10)  # 10 FPS for reasonable gameplay speed
        
        # Clean up
        pygame.quit()
        return "Game ended successfully"