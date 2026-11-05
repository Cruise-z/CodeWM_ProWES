"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
interaction between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game lifecycle.
    
    This class manages the game state, updates game elements, and
    controls the main game loop.
    """
    
    def __init__(self, 
                 screen_width: int = 800,
                 screen_height: int = 600,
                 grid_width: int = 40,
                 grid_height: int = 30,
                 segment_size: int = 20,
                 initial_snake_length: int = 3) -> None:
        """
        Initialize the game with specified parameters.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            grid_width: Width of the game grid in segments
            grid_height: Height of the game grid in segments
            segment_size: Size of each grid segment in pixels
            initial_snake_length: Initial length of the snake
        """
        # Game configuration
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
        self.initial_snake_length = initial_snake_length
        
        # Game state
        self.snake: Optional[Snake] = None
        self.food: Optional[Food] = None
        self.collision: Optional[Collision] = None
        self.score: int = 0
        self.game_over: bool = False
        
        # Pygame setup
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        self.clock = pygame.time.Clock()
        
    def _initialize_game_elements(self) -> None:
        """Initialize all game elements."""
        # Create snake
        initial_position = (self.grid_width // 2 * self.segment_size,
                           self.grid_height // 2 * self.segment_size)
        self.snake = Snake(initial_position, self.segment_size)
        
        # Create food
        self.food = Food(self.grid_width, self.grid_height, self.segment_size)
        
        # Create collision detector
        self.collision = Collision(self.grid_width, self.grid_height, self.segment_size)
        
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
        """Update the game state including snake movement and collision checking."""
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Get current game state
        snake_head = self.snake.get_head_position()
        snake_body = self.snake.get_body_positions()
        food_position = self.food.get_position()
        
        # Check for collisions
        collision_results = self.collision.check_collision(
            snake_head, food_position, snake_body
        )
        
        # Handle collisions
        if collision_results["boundary_collision"] or collision_results["self_collision"]:
            self.game_over = True
            return
            
        # Check if snake ate food
        if collision_results["food_collision"]:
            # Grow the snake
            self.snake.grow()
            
            # Increase score
            self.score += 10
            
            # Generate new food
            self.food.generate_food()
            
    def _draw_game_elements(self) -> None:
        """Draw all game elements on the screen."""
        # Fill screen with background color
        self.screen.fill((0, 0, 0))  # Black background
        
        # Draw snake
        for segment in self.snake.segments:
            pygame.draw.rect(
                self.screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            )
            
        # Draw food
        food_pos = self.food.get_position()
        pygame.draw.rect(
            self.screen,
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0], food_pos[1], self.segment_size, self.segment_size)
        )
        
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
        # Initialize game elements
        self._initialize_game_elements()
        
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
            
            # Draw everything
            self._draw_game_elements()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS
            
        return "game_over" if self.game_over else "quit"