"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and manages the interaction
between game entities including the snake, food, and collision detection.
"""

import pygame
from typing import Tuple, Optional
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the game lifecycle.
    
    This class manages the game state, updates game entities, and handles
    the main game loop execution.
    """
    
    def __init__(self, 
                 screen_width: int = 800,
                 screen_height: int = 600,
                 grid_width: int = 40,
                 grid_height: int = 30,
                 segment_size: int = 20,
                 initial_speed: int = 10) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            grid_width: Width of the game grid in segments
            grid_height: Height of the game grid in segments
            segment_size: Size of each grid segment in pixels
            initial_speed: Initial speed of the snake in segments per second
        """
        # Screen and grid configuration
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
        self.initial_speed = initial_speed
        
        # Game state
        self.snake: Optional[Snake] = None
        self.food: Optional[Food] = None
        self.collision: Optional[Collision] = None
        self.score = 0
        self.game_over = False
        
        # Pygame setup
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        self.clock = pygame.time.Clock()
        
        # Initialize game entities
        self._initialize_game()
    
    def _initialize_game(self) -> None:
        """Initialize game entities and set up the initial game state."""
        # Create snake at center of screen
        start_x = self.screen_width // 2
        start_y = self.screen_height // 2
        self.snake = Snake((start_x, start_y), self.segment_size)
        
        # Create food
        self.food = Food(self.grid_width, self.grid_height, self.segment_size)
        
        # Create collision detector
        self.collision = Collision(self.grid_width, self.grid_height, self.segment_size)
        
        # Reset game state
        self.score = 0
        self.game_over = False
    
    def _handle_input(self) -> None:
        """Handle keyboard input for changing snake direction."""
        keys = pygame.key.get_pressed()
        
        if keys[pygame.K_UP]:
            self.snake.change_direction((0, -1))
        elif keys[pygame.K_DOWN]:
            self.snake.change_direction((0, 1))
        elif keys[pygame.K_LEFT]:
            self.snake.change_direction((-1, 0))
        elif keys[pygame.K_RIGHT]:
            self.snake.change_direction((1, 0))
    
    def _update(self) -> None:
        """
        Update game state for one frame.
        
        This method handles snake movement, collision detection, and
        food consumption logic.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        if (self.collision.check_wall_collision(self.snake) or 
            self.collision.check_self_collision(self.snake)):
            self.game_over = True
            return
        
        # Check if snake ate food
        if self.collision.check_collision(self.snake, self.food):
            # Grow snake and generate new food
            self.snake.grow()
            self.food.generate_food()
            self.score += 1
    
    def _draw(self) -> None:
        """Draw all game elements to the screen."""
        # Fill screen with black background
        self.screen.fill((0, 0, 0))
        
        if not self.game_over:
            # Draw snake
            for segment in self.snake.segments:
                pygame.draw.rect(
                    self.screen,
                    (0, 255, 0),  # Green color
                    pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
                )
            
            # Draw food
            pygame.draw.rect(
                self.screen,
                (255, 0, 0),  # Red color
                self.food.get_rect()
            )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self.game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            restart_font = pygame.font.Font(None, 36)
            restart_text = restart_font.render("Press R to restart", True, (255, 255, 255))
            
            # Center the text
            game_over_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2 - 30))
            restart_rect = restart_text.get_rect(center=(self.screen_width//2, self.screen_height//2 + 30))
            
            self.screen.blit(game_over_text, game_over_rect)
            self.screen.blit(restart_text, restart_rect)
        
        # Update display
        pygame.display.flip()
    
    def _handle_events(self) -> None:
        """Process pygame events."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                pygame.quit()
                exit()
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_r and self.game_over:
                    self._initialize_game()
    
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game execution flow, handling input,
        updating game state, and rendering the display at a consistent
        frame rate.
        """
        running = True
        while running:
            # Handle events
            self._handle_events()
            
            # Handle input
            self._handle_input()
            
            # Update game state
            self._update()
            
            # Draw everything
            self._draw()
            
            # Control game speed
            self.clock.tick(self.initial_speed)