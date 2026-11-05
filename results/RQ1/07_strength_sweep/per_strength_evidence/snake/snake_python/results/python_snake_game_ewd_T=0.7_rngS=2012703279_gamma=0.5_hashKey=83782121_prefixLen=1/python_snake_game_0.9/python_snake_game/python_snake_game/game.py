"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that manages the game lifecycle and state.
    
    This class handles the game loop, user input, updates game state,
    and renders the game elements on screen.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 segment_size: int = 20, initial_speed: int = 10) -> None:
        """
        Initialize the game with specified parameters.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each snake segment and food item in pixels
            initial_speed: Initial game speed (frames per second)
        """
        # Game configuration
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        self.initial_speed = initial_speed
        
        # Game state
        self.snake: Optional[Snake] = None
        self.food: Optional[Food] = None
        self.score: int = 0
        self.game_over: bool = False
        
        # Initialize pygame display
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        self.clock = pygame.time.Clock()
        
    def _initialize_game_state(self) -> None:
        """Initialize the game state with default values."""
        # Create snake at center of screen
        center_x = self.screen_width // 2
        center_y = self.screen_height // 2
        initial_position = (center_x - center_x % self.segment_size,
                           center_y - center_y % self.segment_size)
        
        self.snake = Snake(initial_position, self.segment_size)
        self.food = Food(self.screen_width // self.segment_size,
                        self.screen_height // self.segment_size,
                        self.segment_size)
        self.score = 0
        self.game_over = False
        
    def _handle_input(self) -> None:
        """Handle user input for snake direction changes."""
        keys = pygame.key.get_pressed()
        
        if keys[pygame.K_UP]:
            self.snake.change_direction((0, -1))
        elif keys[pygame.K_DOWN]:
            self.snake.change_direction((0, 1))
        elif keys[pygame.K_LEFT]:
            self.snake.change_direction((-1, 0))
        elif keys[pygame.K_RIGHT]:
            self.snake.change_direction((1, 0))
            
    def _update_game_state(self) -> None:
        """Update the game state including snake movement and collision checks."""
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        collision_detected = Collision.check_collision(
            self.snake, self.food, self.screen_width, self.screen_height)
        
        if collision_detected:
            self.game_over = True
            return
            
        # Check for food collision
        if Collision.check_food_collision(self.snake, self.food):
            # Grow the snake and generate new food
            self.snake.grow()
            self.food.generate_food()
            self.score += 1
            
    def _render(self) -> None:
        """Render all game elements on screen."""
        # Fill screen with black background
        self.screen.fill((0, 0, 0))
        
        if self.snake:
            # Draw snake segments
            for segment in self.snake.segments:
                segment_rect = self.snake.get_rect(segment)
                pygame.draw.rect(self.screen, (0, 255, 0), segment_rect)
                
        if self.food:
            # Draw food
            food_rect = self.food.get_rect()
            pygame.draw.rect(self.screen, (255, 0, 0), food_rect)
            
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self.game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            text_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2))
            self.screen.blit(game_over_text, text_rect)
            
        # Update display
        pygame.display.flip()
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the game result ("game_over" or "quit")
        """
        # Initialize game state
        self._initialize_game_state()
        
        # Main game loop
        running = True
        while running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    if event.key == pygame.K_ESCAPE:
                        running = False
                        
            # Handle input
            self._handle_input()
            
            # Update game state
            self._update_game_state()
            
            # Render everything
            self._render()
            
            # Control game speed
            self.clock.tick(self.initial_speed)
            
        return "game_over" if self.game_over else "quit"